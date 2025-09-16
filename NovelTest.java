public class NovelTest {
    public static void main(String[] args) {
        Novel novel1 = new Novel("The Great Gatsby", "F. Scott Fitzgerald", "Fiction", 97, 10.99);
        Novel novel2 = new Novel("To Kill a Mockingbird", "Harper Lee", "Fiction", 10, 7.99);
        Novel novel3 = new Novel("1984", "George Orwell", "Dystopian", 90, 9.99);

        System.out.println("Detail Novel 1:");
        novel1.display();
        System.out.println();

        System.out.println("Detail Novel 2:");
        novel2.display();
        System.out.println();

        System.out.println("Detail Novel 3:");
        novel3.display();
        System.out.println();
    }
    
}

