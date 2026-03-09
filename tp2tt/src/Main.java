public class Main {
    public static void main(String[] args) {
        ReaderFile read = new ReaderFile();
        Tweet tweet1 = new Tweet("5","tutu",1);
        Tweet tweet2 = new Tweet("6","tata",2);
        Tweet tweet3 = new Tweet("7","toto",3);

        read.inserirNoInicio(tweet1);
        read.inserirNoInicio(tweet2);
        read.inserirNoInicio(tweet3);
        read.imprimir();
    }
}