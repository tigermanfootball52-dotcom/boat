public class Boat
{
  private String make;
  private String model;
  private int year;
  private int MPG;

  public Boat()
  {
      make = "Bennington";
      model = "Cruiser";
      year = 2018;
      MPG = 6;
  }

  public Boat(String Ma, String Mo, int y, int mpg)
  {
      make = Ma;
      model = Mo;
      year = y;
      MPG = mpg;
  }
  public String getMake()
  {
      return "Make" + make;
  }
  public void setMake(String Ma)
  {
        make = Ma;
 }
  public String getModel()
  {
      return "Model: " + model;
  }
  public void setModel(String Mo)
  {
        model = Mo;
  }
  public String getYear()
  {
      return "Year: " + year;
  }
  public void setYear(int y)
  {
        year = y;
  }
  public String getMPG()
  {
      return "MPG: " + MPG;
  }
  public void setMPG(int mpg)
  {
        MPG = mpg;
  }
  public String toString ()
  {
      return "Make: " + make + " Model: " + model + " Year: " + year + " MPG: " + MPG;
  }
}