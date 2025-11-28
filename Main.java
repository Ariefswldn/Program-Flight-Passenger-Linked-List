public class Main {

    // ==================================
    // CLASS PASSENGER
    // ==================================
    static class Passenger {
        String name;
        Passenger next;

        public Passenger(String name) {
            this.name = name;
            this.next = null;
        }
    }

    // ==================================
    // CLASS FLIGHT
    // ==================================
    static class Flight {
        private Passenger head;

        public Flight() {
            this.head = null;
        }

        // Tambah penumpang di akhir
        public void addPassenger(String name) {
            Passenger newPassenger = new Passenger(name);

            if (head == null) {
                head = newPassenger;
                return;
            }

            Passenger current = head;
            while (current.next != null) {
                current = current.next;
            }

            current.next = newPassenger;
        }

        // Hapus penumpang berdasarkan nama
        public void removePassenger(String name) {
            if (head == null) {
                System.out.println("Daftar penumpang kosong.");
                return;
            }

            // Jika yang dihapus adalah head
            if (head.name.equals(name)) {
                head = head.next;
                return;
            }

            Passenger current = head;
            Passenger prev = null;

            while (current != null && !current.name.equals(name)) {
                prev = current;
                current = current.next;
            }

            if (current == null) {
                System.out.println("Penumpang '" + name + "' tidak ditemukan.");
                return;
            }

            prev.next = current.next;
        }

        // Tampilkan semua penumpang
        public void displayPassengers() {
            if (head == null) {
                System.out.println("Tidak ada penumpang dalam daftar.");
                return;
            }

            Passenger current = head;
            System.out.println("Daftar Penumpang:");
            while (current != null) {
                System.out.println("- " + current.name);
                current = current.next;
            }
        }
    }

    // ==================================
    // MAIN PROGRAM (TEST)
    // ==================================
    public static void main(String[] args) {
        Flight flight = new Flight();

        flight.addPassenger("Andi");
        flight.addPassenger("Budi");
        flight.addPassenger("Citra");

        System.out.println("Sebelum dihapus:");
        flight.displayPassengers();

        System.out.println("\nMenghapus penumpang 'Budi'...");
        flight.removePassenger("Budi");

        System.out.println("\nSetelah dihapus:");
        flight.displayPassengers();
    }
}

