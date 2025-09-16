public class Novel {
    private String title;
    private String author;
    private String genre;
    private int ISBN;
    private double price;

    public Novel(String title, String author, String genre, int ISBN, double price) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.ISBN = ISBN;
        this.price = price;}

        public void display(){
            System.out.println("Judul Novel: " + title);
            System.out.println("Penulis: " + author);
            System.out.println("Genre: " + genre);
            System.out.println("ISBN: " + ISBN);
            System.out.println("Harga: " + price);
        }
    
    
}
    

