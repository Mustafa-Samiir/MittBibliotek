import services.BookService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookService service = new BookService();

        while (true) {
            System.out.println("\n--- BIBLIOTEKSSYSTEM ---");
            System.out.println("1. Lista böcker      2. Sök (Titel)      3. Sök (Kategori)");
            System.out.println("4. Låna en bok       5. Lämna tillbaka   6. Min profilsida");
            System.out.println("7. Uppdatera mail    8. Skapa konto      9. Lägg till bok");
            System.out.println("10. Redigera bok     11. Ta bort bok     12. Lägg till författare");
            System.out.println("13. Redigera förf.   14. Kategorisera    15. Visa alla medlemmar");
            System.out.println("16. Förläng lån      17. Visa alla lån   0. Avsluta");
            System.out.print("Välj: ");
            String choice = sc.nextLine();

            try {
                switch (choice) {
                    case "1": service.getAllBooks().forEach(System.out::println); break;
                    case "2": System.out.print("Sökord: "); service.search(sc.nextLine()).forEach(System.out::println); break;
                    case "3": System.out.print("Kategori: "); service.getByCat(sc.nextLine()).forEach(System.out::println); break;
                    case "4":
                        System.out.print("Bok ID: "); int bId = Integer.parseInt(sc.nextLine());
                        System.out.print("Medlem ID: "); int mId = Integer.parseInt(sc.nextLine());
                        System.out.println(service.borrow(bId, mId)); break;
                    case "5":
                        System.out.print("Bok ID: "); int rbId = Integer.parseInt(sc.nextLine());
                        System.out.print("Medlem ID: "); int rmId = Integer.parseInt(sc.nextLine());
                        System.out.println(service.returnB(rbId, rmId)); break;
                    case "6": System.out.print("Ditt ID: "); service.showProfile(Integer.parseInt(sc.nextLine())); break;
                    case "7":
                        System.out.print("ID: "); int uId = Integer.parseInt(sc.nextLine());
                        System.out.print("Ny mail: "); System.out.println(service.updateMail(uId, sc.nextLine())); break;
                    case "8":
                        System.out.print("Förnamn: "); String f = sc.nextLine();
                        System.out.print("Efternamn: "); String l = sc.nextLine();
                        System.out.print("Mail: "); System.out.println(service.addMember(f, l, sc.nextLine())); break;
                    case "9":
                        System.out.print("Titel: "); String t = sc.nextLine();
                        System.out.print("ISBN: "); String i = sc.nextLine();
                        System.out.print("År: "); int y = Integer.parseInt(sc.nextLine());
                        System.out.print("Antal: "); int c = Integer.parseInt(sc.nextLine());
                        System.out.println(service.addBook(t, i, y, c)); break;
                    case "10":
                        System.out.print("ID: "); int eId = Integer.parseInt(sc.nextLine());
                        System.out.print("Titel: "); String et = sc.nextLine();
                        System.out.println(service.editBook(eId, et, sc.nextLine())); break;
                    case "11": System.out.print("Bok ID: "); System.out.println(service.removeBook(Integer.parseInt(sc.nextLine()))); break;
                    case "12":
                        System.out.print("Förnamn: "); String af = sc.nextLine();
                        System.out.print("Efternamn: "); System.out.println(service.addAuth(af, sc.nextLine())); break;
                    case "13":
                        System.out.print("ID: "); int aid = Integer.parseInt(sc.nextLine());
                        System.out.print("Fnamn: "); String naf = sc.nextLine();
                        System.out.println(service.editAuth(aid, naf, sc.nextLine())); break;
                    case "14":
                        System.out.print("Bok ID: "); int catBId = Integer.parseInt(sc.nextLine());
                        System.out.print("Kategori ID: "); System.out.println(service.linkCat(catBId, Integer.parseInt(sc.nextLine()))); break;
                    case "15": service.showAllMembers(); break;
                    case "16":
                        System.out.print("Bok ID: "); int exB = Integer.parseInt(sc.nextLine());
                        System.out.print("Medlem ID: "); System.out.println(service.extend(exB, Integer.parseInt(sc.nextLine()))); break;
                    case "17": service.showAllLoans(); break;
                    case "0": System.exit(0);
                    default: System.out.println("Ogiltigt val.");
                }
            } catch (Exception e) { System.out.println("⚠️ Fel: " + e.getMessage()); }
        }
    }
}