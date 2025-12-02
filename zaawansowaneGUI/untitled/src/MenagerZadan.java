import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableModel;
import java.text.DecimalFormat;
import javax.swing.table.DefaultTableCellRenderer;


class MenagerZadan extends JFrame {
    private ProductTableModel model;
    private JTable tabela;
    public MenagerZadan() {

        setTitle("Moje pierwsze okno");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        JTabbedPane zakladki = new JTabbedPane();

        List<Product> produkty = new ArrayList<>();
        produkty.add(new Product("Chleb", 10, 3.50, false));

        model = new ProductTableModel(produkty);
        tabela = new JTable(model);

        tabela.getColumnModel().getColumn(2).setCellEditor(new EdytorCeny());
        tabela.getColumnModel().getColumn(1).setCellRenderer(new RenderIlosc());

        JPanel panelKontrolny = new JPanel();
        JButton btnDodaj = new JButton("Dodaj Nowy Produkt");
        JButton btnUsun = new JButton("Usuń Wybrany");

        btnDodaj.addActionListener(e -> {
            JTextField nazwaField = new JTextField();
            JTextField iloscField = new JTextField();
            JTextField cenaField = new JTextField();
            JCheckBox kruchliwyCheckBox = new JCheckBox("Kruchliwy");

            Object[] wiadomosc = {
                    "Nazwa:", nazwaField,
                    "Ilość:", iloscField,
                    "Cena:", cenaField,
                    kruchliwyCheckBox
            };
            int option = JOptionPane.showConfirmDialog(null, wiadomosc, "Dodaj produkt", JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                try {
                    String nazwa = nazwaField.getText();
                    int ilosc = Integer.parseInt(iloscField.getText());
                    double cena = Double.parseDouble(cenaField.getText());
                    boolean kruchliwy = kruchliwyCheckBox.isSelected();

                    model.dodajProduct(new Product(nazwa, ilosc, cena, kruchliwy));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Błędne dane");
                }
            }
        });

        btnUsun.addActionListener(e -> {
            int wybrany = tabela.getSelectedRow();
            if (wybrany >= 0) {
                model.usunProduct(wybrany);
            }
        });

        panelKontrolny.add(btnDodaj);
        panelKontrolny.add(btnUsun);

        JPanel panelzakladka1 = new JPanel(new BorderLayout());
        JScrollPane scrollPane = new JScrollPane(tabela);
        panelzakladka1.add(scrollPane, BorderLayout.CENTER);
        panelzakladka1.add(panelKontrolny, BorderLayout.SOUTH);

        JPanel panelzakladka2 = new JPanel();
        panelzakladka2.add(new JLabel("Miejsce na przyszłe wykresy/statystyki"));

        zakladki.addTab("Przegląd Produktów",panelzakladka1);
        zakladki.addTab("Raporty",panelzakladka2);

        add(zakladki);

        setVisible(true);
    }

    public class ProductTableModel extends AbstractTableModel {
        private List<Product> produkty;
        private String[] nazwyKolumn = {"Nazwa","Ilosc","Cena","Czy kruchliwy"};

        public ProductTableModel(List<Product> produkty) {
            this.produkty = produkty;
        }

        @Override
        public int getRowCount() { return produkty.size(); }

        @Override
        public int getColumnCount() { return nazwyKolumn.length; }

        @Override
        public String getColumnName(int column) { return nazwyKolumn[column]; }

        @Override
        public Object getValueAt(int rowIndex, int columnIndex) {
            Product p = produkty.get(rowIndex);
            switch (columnIndex) {
                case 0: return p.getNazwa();
                case 1: return p.getIlosc();
                case 2: return p.getCena();
                case 3: return p.getKruchliwy();
                default: return null;
            }
        }

        public void dodajProduct(Product p) {
            produkty.add(p);
            fireTableRowsInserted(produkty.size()-1, produkty.size()-1);
        }

        public void usunProduct(int index) {
            produkty.remove(index);
            fireTableRowsDeleted(index, index);
        }
    }

    class EdytorCeny extends DefaultCellEditor {
        private DecimalFormat df = new DecimalFormat("#0.00");
        public EdytorCeny() {
            super(new JTextField());
        }
        @Override
        public Object getCellEditorValue() {
            String text = ((JTextField) getComponent()).getText();
            try {
                double val = Double.parseDouble(text);
                return Double.valueOf(df.format(val).replace(",", "."));
            } catch (NumberFormatException e) {
                return 0.00;
            }
        }
    }

    class RenderIlosc extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            if (value instanceof Integer && (Integer) value <= 5) {
                c.setBackground(Color.ORANGE);
            } else {
                c.setBackground(Color.WHITE);
            }
            return c;
        }
    }
    public static void main(String[] args) {
        new MenagerZadan();
    }
}

