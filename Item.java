
public class Item
{
    public String title;
    public int year;
    
    //default
    public Item()
    {
        
    }
    
    public Item(String title, int year)
    {
        this.title = title;
        this.year = year;
    }

    public String getTitle()
    {
        return title;
    }

    public int getYear()
    {
        return year;
    }
    
    public void setTitle(String title)
    {
        this.title = title;
    }
    
    public void setYear(int year)
    {
        this.year = year;
    }
    
    public String toString()
    {
        return "Title: " + title + ", Year: " + year;
    }
}