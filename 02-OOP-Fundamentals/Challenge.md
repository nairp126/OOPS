# Challenge: The RPG Hero Factory

## 🟢 Beginner — Build the Hero Hierarchy

### Problem Statement

You are building the character system for a text-based RPG. Create an abstract base class `Hero` with encapsulated `name` and `health` fields, then implement two concrete subclasses: `Warrior` and `Mage`.

Requirements:
- `Hero` is `abstract` and holds `name` (String) and `health` (int) as `private` fields with public getters.
- `Hero` has a `takeDamage(int amount)` method that reduces health but never lets it drop below 0.
- `Hero` declares an `abstract void attack()` method.
- `Warrior` starts with 100 health and prints `"[Name] swings a heavy sword!"` when `attack()` is called.
- `Mage` starts with 50 health and prints `"[Name] casts a fireball!"` when `attack()` is called.

In `main`, create one `Warrior` and one `Mage`, call `attack()` on each, then deal 30 damage to the Mage and print their remaining health.

### Acceptance Criteria

1. `health` is `private` — direct assignment like `hero.health = -10` must not compile.
2. `takeDamage` clamps health to 0 (e.g., dealing 999 damage to a 50-health Mage leaves health at 0, not negative).
3. `Warrior` and `Mage` both call `super(name, hp)` in their constructors.
4. Calling `attack()` on a `Hero` reference dispatches to the correct subclass implementation (polymorphism).
5. Output for the starter scenario matches exactly:
   ```
   Thor swings a heavy sword!
   Merlin casts a fireball!
   Merlin's health: 20
   ```

---

## 🟡 Intermediate — Abilities and the Spellbook Interface

### Problem Statement

Extend the Beginner system by introducing a `Spellbook` interface and a resource system for each hero type.

Requirements:
- Define an interface `Spellbook` with a single method `castSpell()`.
- `Mage` implements `Spellbook`. `castSpell()` costs 10 mana (starting mana: 50). If mana is insufficient, print `"Not enough mana!"` instead of casting.
- Add a `Warrior`-specific method `shieldBlock()` that prints `"[Name] raises their shield, blocking the next attack!"`.
- Create a third subclass `Paladin extends Warrior implements Spellbook`. A Paladin starts with 80 health and 30 mana. Their `attack()` prints `"[Name] strikes with a holy blade!"` and `castSpell()` costs 15 mana.
- In `main`, demonstrate all three hero types, call `castSpell()` on the Mage until mana runs out, and show the "Not enough mana!" guard.

### Acceptance Criteria

1. `Spellbook` is a proper Java `interface` — not an abstract class.
2. `Mage.castSpell()` correctly deducts mana and refuses to cast when mana < 10.
3. `Paladin` inherits `takeDamage` and `shieldBlock` from `Warrior` without re-implementing them.
4. A `Spellbook` reference can hold both a `Mage` and a `Paladin` (interface polymorphism).
5. Mana values are `private` with a public getter; they cannot be set directly from outside the class.

<details><summary>Hint</summary>

Declare `private int mana` in both `Mage` and `Paladin` — they don't share a common parent that holds mana, so each class manages its own.

For the interface, remember that `implements` comes after `extends` in the class declaration:
```java
class Paladin extends Warrior implements Spellbook { ... }
```

To demonstrate interface polymorphism in `main`:
```java
Spellbook[] casters = { new Mage("Merlin"), new Paladin("Arthur") };
for (Spellbook s : casters) s.castSpell();
```

Loop `mage.castSpell()` six times — after five casts the mana hits 0 and the sixth should print the guard message.

</details>

---

## 🔴 Advanced — The Battle Arena

### Problem Statement

Build a turn-based battle simulator that pits two heroes against each other. This challenge combines OOP from this module with **arrays, loops, and control flow from 01-Basics**.

Requirements:
- Reuse (or recreate) the `Hero` hierarchy from the previous tiers.
- Add an `int attackPower` field to each hero (Warrior: 15, Mage: 25, Paladin: 20).
- Write a `BattleArena` class with a static method `simulate(Hero a, Hero b)` that runs a turn-based loop:
  - Each round, both heroes attack each other simultaneously (apply damage to both before checking for defeat).
  - After each round, print the round number and both heroes' current health.
  - The loop ends when at least one hero's health reaches 0.
  - Print the winner (or "Draw!" if both reach 0 in the same round).
- In `main`, run at least two different match-ups (e.g., Warrior vs Mage, Paladin vs Mage) and print a match summary showing total rounds fought.

This challenge requires: `while` loops and `for` loops (01-Basics/04-Loops), `if-else` control flow (01-Basics/03-ControlFlow), and the full OOP hierarchy from this module.

### Acceptance Criteria

1. The battle loop uses a `while` or `for` loop — no recursion.
2. Damage is applied to both heroes before either is checked for defeat (simultaneous resolution).
3. The correct winner is identified, including the "Draw!" edge case.
4. Round-by-round output follows the format:
   ```
   Round 1: Thor (HP: 85) vs Merlin (HP: 25)
   Round 2: Thor (HP: 70) vs Merlin (HP: 0)
   Winner: Thor!
   ```
5. `BattleArena.simulate` works with any two `Hero` subclass instances — it must accept `Hero` references, not concrete types.
6. The match summary printed after all match-ups shows the correct total round count for each fight.

<details><summary>Hint</summary>

Structure `simulate` around a round counter and a `while` loop:
```java
public static int simulate(Hero a, Hero b) {
    int round = 0;
    while (a.getHealth() > 0 && b.getHealth() > 0) {
        round++;
        a.takeDamage(b.getAttackPower()); // simultaneous — apply both before printing
        b.takeDamage(a.getAttackPower());
        System.out.printf("Round %d: %s (HP: %d) vs %s (HP: %d)%n",
            round, a.getName(), a.getHealth(), b.getName(), b.getHealth());
    }
    // determine winner after the loop
    if (a.getHealth() == 0 && b.getHealth() == 0) System.out.println("Draw!");
    else if (a.getHealth() == 0) System.out.println("Winner: " + b.getName() + "!");
    else System.out.println("Winner: " + a.getName() + "!");
    return round;
}
```

Remember to add `getAttackPower()` to `Hero` (or pass it as a parameter). Since `attackPower` is set per subclass, the cleanest approach is to add it as a `protected` field in `Hero` and set it via the constructor.

For the match summary, store the return value of each `simulate` call and print it after all matches are done — this is a good use of a simple `int[]` array to collect results.

</details>
