public class Product {
    private String nazwa;
    private int ilosc;
    private double cena;
    private boolean kruchliwy;

    public Product(String nazwa, int ilosc,double cena,boolean kruchliwy ) {
        this.nazwa = nazwa;
        this.cena = cena;
        this.ilosc = ilosc;
        this.kruchliwy = kruchliwy;
    }
    public String getNazwa() { return nazwa; }
    public double getCena() { return cena; }
    public int getIlosc() { return ilosc; }
    public boolean getKruchliwy() {return kruchliwy;}

    public void setNazwa(String nazwa) { this.nazwa = nazwa; }
    public void setIlosc(int ilosc) { this.ilosc = ilosc; }
    public void setCena(double cena) { this.cena = cena; }
    public void setKruchliwy(boolean kruchliwy) { this.kruchliwy = kruchliwy; }

}

