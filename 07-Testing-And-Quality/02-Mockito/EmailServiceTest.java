// EmailServiceTest.java — 07-Testing-And-Quality/02-Mockito
// Concept: Mockito verify(), ArgumentCaptor, and spy()
// Module: 07-Testing-And-Quality
//
// Beyond basic stubbing, Mockito provides:
//   verify()         — assert a method was called (with specific args)
//   ArgumentCaptor   — capture the argument passed to a mock method
//   spy()            — partial mock: real object with some methods stubbed

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmailServiceTest {

    // Interfaces/classes to mock
    interface EmailSender {
        void send(String to, String subject, String body);
        boolean isAvailable();
    }

    // Service under test — depends on EmailSender
    static class NotificationService {
        private final EmailSender sender;

        NotificationService(EmailSender sender) {
            this.sender = sender;
        }

        void notifyUser(String email, String message) {
            if (!sender.isAvailable()) {
                throw new RuntimeException("Email service unavailable");
            }
            sender.send(email, "Notification", message);
        }

        void notifyAll(List<String> emails, String message) {
            emails.forEach(e -> sender.send(e, "Broadcast", message));
        }
    }

    @Mock
    EmailSender mockSender;

    @Captor
    ArgumentCaptor<String> toCaptor;  // captures the 'to' argument

    // --- verify(): assert a method was called with specific arguments ---
    @Test
    void notifyUser_sendsEmailWithCorrectArguments() {
        when(mockSender.isAvailable()).thenReturn(true);

        NotificationService service = new NotificationService(mockSender);
        service.notifyUser("alice@example.com", "Hello Alice");

        // Verify send() was called exactly once with these exact arguments
        verify(mockSender, times(1)).send("alice@example.com", "Notification", "Hello Alice");
    }

    // --- ArgumentCaptor: capture and inspect arguments ---
    @Test
    void notifyAll_sendsToAllRecipients() {
        List<String> recipients = List.of("a@x.com", "b@x.com", "c@x.com");
        NotificationService service = new NotificationService(mockSender);
        service.notifyAll(recipients, "Broadcast message");

        // Capture all 'to' arguments across all send() calls
        verify(mockSender, times(3)).send(toCaptor.capture(), eq("Broadcast"), anyString());
        List<String> captured = toCaptor.getAllValues();
        assertEquals(recipients, captured);
    }

    // --- spy(): real object with selective stubbing ---
    @Test
    void spy_callsRealMethodUnlessStubbed() {
        List<String> realList = new ArrayList<>();
        List<String> spyList = spy(realList);  // wraps the real list

        spyList.add("one");   // calls the REAL add()
        spyList.add("two");

        // Stub only the size() method
        when(spyList.size()).thenReturn(100);

        assertEquals(100, spyList.size());  // stubbed — returns 100
        assertEquals("one", spyList.get(0)); // real — returns actual element
    }
}
