class Book{
    private String title;
    private String author;

    public Book(String t, String a){
        this.title=t;
        this.author=a;
    }
    public String getTitle(){
        return title;
    }
}

class Professor{
    private String name;

    public Professor(String n){
        this.name=n;
    }

    public String getName() {
        return name;
    }
}

class Library{
    Professor p;
    Book b;


    public void checkout(Professor p, Book b){
        System.out.println(p.getName()+" has checked out "+b.getTitle()+" for research.");
    }
}

public class p3 {
    public static void main(String[] args){
        Professor prof=new Professor("Pinto");
        Book b=new Book("calculus", "unknown");
        Library math=new Library();
        math.checkout(prof, b);

    }
}
