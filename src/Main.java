public class Main {
    public static void main(String[] args) {
        Flight list = new Flight();

        list.addPassenger("Iqbal");
        list.addPassenger("Radit");
        list.addPassenger("Rival");
        list.addPassenger("Dermawan");

        System.out.println("=========Penumpang=======");
        list.displayPassenger();

        list.deletePassenger("Iqbal");
        System.out.println(" Penumpang setelah menghapus 'Iqbal':");
        list.displayPassenger();
    }
}