public class IronManSuit {
    private boolean isPowered; // Флаг активности костюма

    public IronManSuit() {
        // При создании костюм выключен
        isPowered = false;
    }

    /**
     * Активирует системы костюма
     */
    public void powerUp() {
        isPowered = true;
    }

    /**
     * Активирует систему полета
     * @return true если костюм включен и может летать
     */
    public boolean fly() {
        return isPowered;
    }

    /**
     * Производит репульсорный выстрел
     * @return мощность выстрела (100 единиц при активном костюме)
     */
    public int fireRepulsor() {
        return isPowered ? 100 : 0;
    }
}