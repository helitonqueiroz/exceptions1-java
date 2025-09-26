package application;

import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

import model.entities.Reservation;

public class Program {
    public static void main(String[] args) throws ParseException {

        Scanner sc = new Scanner((System.in));
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.print("Quarto número: ");
        int number = sc.nextInt();
        System.out.print(" Data de check-in (dd/mm/aaaa): ");
        Date checkIn = sdf.parse(sc.next());
        System.out.print(" Data de check-out (dd/mm/aaaa): ");
        Date checkOut = sdf.parse(sc.next());

        if (!checkOut.after(checkIn)) {
            System.out.println("Erro na reserva: data de check-out deve ser depois da data de check-in.");
        } else {
            Reservation reservation = new Reservation(number, checkIn, checkOut);
            System.out.println("Reserva: " + reservation);

            System.out.println();
            System.out.println("Entre com os dados para atualizar a reserva:");
            System.out.print(" Data de check-in (dd/mm/aaaa): ");
            checkIn = sdf.parse(sc.next());
            System.out.print(" Data de check-out (dd/mm/aaaa): ");
            checkOut = sdf.parse(sc.next());

            Date now = new Date();
            if (checkIn.before(now) || checkOut.before(now)) {
                System.out.println("Erro na reserva: Atualizações na reserva devem ser para datas futuras.");
            } else if (!checkOut.after(checkIn)) {
                System.out.println("Erro na reserva: data de check-out deve ser depois da data de check-in.");
            } else {
                reservation.updateDates(checkIn, checkOut);
                System.out.println("Reserva: " + reservation);
            }
        }

        sc.close();
    }
}
