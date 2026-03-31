# 🧪 Challenge: Testing & Quality

**Topic**: Unit Testing (JUnit 5), Mocking (Mockito), Test Isolation

---

## 🟢 Beginner — The Broken Discount Engine

### Problem Statement

You have been given a `DiscountEngine` class by a legacy developer. It is supposed to calculate the price after a discount code is applied. BUT... it might have bugs. Or maybe it works? We don't know.

Your job is to write **unit tests** to prove it works (or fail if it doesn't).

**Rules**:

1. A code `"VIP"` gets 20% off.
2. A code `"SALE"` gets 10% off.
3. Any other code gets 0% off.
4. Negative prices should throw an `IllegalArgumentException`.

### 💻 Starter Code

Copy this into `DiscountTest.java`:

```java
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class DiscountEngine {
    public double calculate(double price, String code) {
        if (price < 0) throw new IllegalArgumentException("Negative Price");

        if ("VIP".equals(code)) return price * 0.80;
        if ("SALE".equals(code)) return price * 0.90;

        return price;
    }
}

class DiscountTest {

    // TODO 1: Write a test for the 'VIP' case (20% off)
    @Test
    void testVipDiscount() {
        DiscountEngine engine = new DiscountEngine();
        // assertEquals(expected, actual);
    }

    // TODO 2: Write a test for 'SALE' (10% off)

    // TODO 3: Write a test for validation (negative price)
    // HINT: Use assertThrows(IllegalArgumentException.class, () -> ...)
}
```

### ✅ Acceptance Criteria

1. You must have at least 3 separate `@Test` methods.
2. `testVipDiscount` asserts that `100.0` with code `"VIP"` returns `80.0`.
3. Standard JUnit assertions (`assertEquals`, `assertThrows`) must be used — no manual `if` checks.

---

## 🟡 Intermediate — Mock the Repository

### Problem Statement

You have a `UserService` that depends on a `UserRepository` interface to look up users. You need to test the service logic **without** a real database — use Mockito to mock the repository.

Implement `UserRepository`, `User`, and `UserService`, then write a test that:

1. Mocks `UserRepository`.
2. Programs the mock to return a specific `User` when `findById(1)` is called.
3. Calls `userService.getDisplayName(1)` and asserts the result is `"Hello, Alice"`.
4. Verifies that `findById` was actually called on the mock.

### 💻 Starter Code

```java
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

interface UserRepository {
    User findById(int id);
}

class User {
    private final String name;
    public User(String name) { this.name = name; }
    public String getName() { return name; }
}

class UserService {
    private final UserRepository repo;
    public UserService(UserRepository repo) { this.repo = repo; }

    public String getDisplayName(int id) {
        User user = repo.findById(id);
        return "Hello, " + user.getName();
    }
}

class UserServiceTest {
    // TODO: mock UserRepository, stub findById(1), call getDisplayName(1),
    //       assert result, and verify the mock was called
}
```

### ✅ Acceptance Criteria

1. `UserRepository` is mocked with `Mockito.mock()` — no real implementation used.
2. `when(repo.findById(1)).thenReturn(new User("Alice"))` is used to stub the call.
3. The test asserts `getDisplayName(1)` returns `"Hello, Alice"`.
4. `verify(repo).findById(1)` confirms the interaction happened.

<details><summary>Hint</summary>

- Create the mock: `UserRepository mockRepo = Mockito.mock(UserRepository.class);`
- Inject it via the constructor: `UserService service = new UserService(mockRepo);`
- Stub before calling: `when(mockRepo.findById(1)).thenReturn(new User("Alice"));`
- After the call, use `verify(mockRepo).findById(1);` to assert the interaction.

</details>

---

## 🔴 Advanced — Full Pricing Service

### Problem Statement

Build a `PricingService` that depends on **two** collaborators:

- `DiscountEngine` — calculates the discounted price (reuse from Beginner tier).
- `ProductRepository` — looks up a product's base price by SKU.

Write tests that:

1. Mock **both** `DiscountEngine` and `ProductRepository`.
2. Verify the happy path: `getPrice("SKU-1", "VIP")` returns the correct discounted price.
3. Use `verify()` to assert both dependencies were called with the correct arguments.
4. Test the **null product** edge case: when `ProductRepository` returns `null`, `PricingService` should throw an `IllegalArgumentException`.
5. Test the **zero price** edge case: a product with price `0.0` should return `0.0` regardless of discount code.
6. Test an **unknown discount code**: a code not in the engine should return the full price unchanged.

### 💻 Starter Code

```java
interface ProductRepository {
    Product findBySku(String sku);
}

class Product {
    private final String sku;
    private final double basePrice;
    public Product(String sku, double basePrice) {
        this.sku = sku;
        this.basePrice = basePrice;
    }
    public double getBasePrice() { return basePrice; }
}

class PricingService {
    private final ProductRepository productRepo;
    private final DiscountEngine discountEngine;

    public PricingService(ProductRepository productRepo, DiscountEngine discountEngine) {
        this.productRepo = productRepo;
        this.discountEngine = discountEngine;
    }

    public double getPrice(String sku, String discountCode) {
        Product product = productRepo.findBySku(sku);
        if (product == null) throw new IllegalArgumentException("Product not found: " + sku);
        return discountEngine.calculate(product.getBasePrice(), discountCode);
    }
}
```

### ✅ Acceptance Criteria

1. Both `ProductRepository` and `DiscountEngine` are mocked — no real implementations used.
2. Happy path test: `getPrice("SKU-1", "VIP")` returns the expected discounted value.
3. `verify()` confirms `findBySku("SKU-1")` and `calculate(basePrice, "VIP")` were each called once.
4. Null product test: `findBySku` returns `null` → `getPrice` throws `IllegalArgumentException`.
5. Zero price test: product with `basePrice = 0.0` → result is `0.0` for any code.
6. Unknown code test: an unrecognized discount code returns the full base price.

<details><summary>Hint</summary>

- Mock both dependencies: `Mockito.mock(ProductRepository.class)` and `Mockito.mock(DiscountEngine.class)`.
- For the null product test, stub `when(mockRepo.findBySku("MISSING")).thenReturn(null)` and use `assertThrows`.
- For the zero price test, stub `findBySku` to return a `Product` with `basePrice = 0.0`, then stub `discountEngine.calculate(0.0, anyString())` to return `0.0`.
- Use `verify(mockRepo, times(1)).findBySku(sku)` to confirm the repo was consulted exactly once per call.
- Consider using `@BeforeEach` to set up the mocks and `PricingService` instance once, keeping each test method focused.

</details>
