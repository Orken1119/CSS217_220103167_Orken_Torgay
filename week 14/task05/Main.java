package week14.task05;

public class Main {
    public static void main(String[] args) {
        Combatant hero = new TemporaryShieldSpell(new FlamingSwordDecorator(new SteelArmorDecorator(new BaseWarrior())));
        System.out.println("Buffed -> atk=" + hero.getAttackPower() + ", def=" + hero.getDefenseRating());

        hero = hero.unwrapTemporary();
        System.out.println("After spell expires -> atk=" + hero.getAttackPower() + ", def=" + hero.getDefenseRating());
    }
}

