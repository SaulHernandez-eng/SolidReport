import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

interface Report {
    String generate();
}

class WebReport implements Report {
    public String generate() { 
        return "🌐 CONTENIDO DEL REPORTE WEB:\n- Formato: HTML5/CSS3\n- Estado: Optimizado para navegadores.\n- Fecha: " + java.time.LocalDate.now(); 
    }
}

class PrintReport implements Report {
    public String generate() { 
        return "🖨️ CONTENIDO DEL REPORTE IMPRESO:\n- Formato: PDF (A4)\n- Estado: Listo para impresora.\n- Calidad: 300 DPI."; 
    }
}

class ExcelReport implements Report {
    public String generate() { 
        return "📊 CONTENIDO DEL REPORTE EXCEL:\n- Formato: .XLSX\n- Estado: Fórmulas y celdas calculadas.\n- Hojas: 3 pestañas generadas."; 
    }
}

class ReportFactory {
    private static final Map<String, Supplier<Report>> reports = new HashMap<>();

    public static void register(String type, Supplier<Report> supplier) {
        reports.put(type.toUpperCase(), supplier);
    }

    public static Report create(String type) {
        Supplier<Report> supplier = reports.get(type.toUpperCase());
        if (supplier == null) throw new IllegalArgumentException("Tipo no válido");
        return supplier.get();
    }
}

class ReportRepository {
    public void save(String info) {
        System.out.println("Log: Guardado en DB exitoso.");
    }
}

class ReportService {
    private Report report;
    private ReportRepository repository;

    public ReportService(Report report, ReportRepository repository) {
        this.report = report;
        this.repository = repository;
    }

    public String executeReport() {
        String result = report.generate();
        repository.save(result);
        return result;
    }
}

public class Main extends JFrame {

    private JTextArea areaVisualizacion;

    public Main() {
        setTitle("Consola de Reportes Pro");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        ReportFactory.register("WEB", WebReport::new);
        ReportFactory.register("PRINT", PrintReport::new);
        ReportFactory.register("EXCEL", ExcelReport::new);

        JLabel lblTitulo = new JLabel("Generador Visual de Reportes", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(new FlowLayout());
        panelBotones.add(crearBotonReporte("WEB", new Color(52, 152, 219)));
        panelBotones.add(crearBotonReporte("PRINT", new Color(46, 204, 113)));
        panelBotones.add(crearBotonReporte("EXCEL", new Color(241, 196, 15)));
        add(panelBotones, BorderLayout.CENTER);

        areaVisualizacion = new JTextArea();
        areaVisualizacion.setEditable(false);
        areaVisualizacion.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaVisualizacion.setBackground(new Color(245, 245, 245));
        areaVisualizacion.setBorder(BorderFactory.createTitledBorder("Vista Previa del Reporte"));

        JScrollPane scroll = new JScrollPane(areaVisualizacion);
        scroll.setPreferredSize(new Dimension(480, 250));
        add(scroll, BorderLayout.SOUTH);
    }

    private JButton crearBotonReporte(String tipo, Color color) {
        JButton btn = new JButton(tipo);
        btn.setBackground(color);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addActionListener(e -> {
            try {
                Report report = ReportFactory.create(tipo);
                ReportRepository repository = new ReportRepository();
                ReportService service = new ReportService(report, repository);
                
                String textoReporte = service.executeReport();
                areaVisualizacion.setText(textoReporte);
                
            } catch (Exception ex) {
                areaVisualizacion.setText("Error: " + ex.getMessage());
            }
        });
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
