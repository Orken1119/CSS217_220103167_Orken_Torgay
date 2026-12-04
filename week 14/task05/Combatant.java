package week14.task05;

public interface Combatant {
    int getAttackPower();
    int getDefenseRating();
    Combatant unwrapTemporary();
}

class BaseWarrior implements Combatant {
    @Override public int getAttackPower() { return 15; }
    @Override public int getDefenseRating() { return 10; }
    @Override public Combatant unwrapTemporary() { return this; }
}

abstract class GearDecorator implements Combatant {
    protected final Combatant base;
    GearDecorator(Combatant base) { this.base = base; }
    @Override public int getAttackPower() { return base.getAttackPower(); }
    @Override public int getDefenseRating() { return base.getDefenseRating(); }
}

class SteelArmorDecorator extends GearDecorator {
    SteelArmorDecorator(Combatant base) { super(base); }
    @Override public int getDefenseRating() { return base.getDefenseRating() + 18; }
    @Override public Combatant unwrapTemporary() { return new SteelArmorDecorator(base.unwrapTemporary()); }
}

class FlamingSwordDecorator extends GearDecorator {
    FlamingSwordDecorator(Combatant base) { super(base); }
    @Override public int getAttackPower() { return base.getAttackPower() + 24; }
    @Override public Combatant unwrapTemporary() { return new FlamingSwordDecorator(base.unwrapTemporary()); }
}

class TemporaryShieldSpell extends GearDecorator {
    TemporaryShieldSpell(Combatant base) { super(base); }
    @Override public int getDefenseRating() { return base.getDefenseRating() + 30; }
    @Override public Combatant unwrapTemporary() { return base.unwrapTemporary(); }
}

