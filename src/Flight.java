class Flight {
    Passenger head;

    void addPassenger(String data) {
        Passenger newNode = new Passenger(data);

        if (head == null) {
            head = newNode;
        } else {
            Passenger temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    void displayPassenger() {
        Passenger temp = head;
        while (temp != null) {
            System.out.print(temp.nama);
            if (temp.next != null) {
                System.out.print(" -> ");
            }
            temp = temp.next;
        }
        System.out.println();
    }

    void deletePassenger(String namaPenumpang) {
        Passenger temp = head, prev = null;

        if (temp != null && temp.nama.equals(namaPenumpang)) {
            head = temp.next;
            return;
        }

        while (temp != null && !temp.nama.equals(namaPenumpang)) {
            prev = temp;
            temp = temp.next;
        }

        if (temp == null) return;

        prev.next = temp.next;
    }
}