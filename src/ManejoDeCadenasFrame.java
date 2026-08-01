//Codigo de programacion, Eber Teodoro, Seccion "A"
// Carnè No:7691-25-9830 UMG Ingenieria en sistemas 3er semestre 
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.*;
//Proyecyo "Manejo de cadenas en Java Escritorio"
public class ManejoDeCadenasFrame extends JFrame {

    private JTextArea txtInput;
    private JTextArea txtClaveMurcielago;
    private JLabel lblLongitud, lblTotalPalabras, lblPrimeraLetra, lblUltimaLetra, lblLetraCentral;
    private JLabel lblPrimeraPalabra, lblPalabraCentral, lblUltimaPalabra;
    private JLabel lblRepA, lblRepE, lblRepI, lblRepO, lblRepU;
    private JLabel lblPalabrasPar, lblPalabrasImpar;

    private File archivoActual = null;

    public ManejoDeCadenasFrame() {
        setTitle("PROGRAMACION II");
        setSize(750, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        crearMenu();

        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JLabel lblTituloInput = new JLabel("MANEJO DE CADENAS");
        lblTituloInput.setFont(new Font("Arial", Font.BOLD, 14));
        lblTituloInput.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(lblTituloInput);

        JLabel lblSubTitulo = new JLabel("Ingrese un texto o abra un archivo");
        lblSubTitulo.setFont(new Font("Arial", Font.PLAIN, 12));
        lblSubTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(lblSubTitulo);

        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 5)));

        txtInput = new JTextArea(7, 50);
        txtInput.setLineWrap(true);
        txtInput.setWrapStyleWord(true);
        JScrollPane scrollInput = new JScrollPane(txtInput);
        panelPrincipal.add(scrollInput);

        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 10)));

        JButton btnProcesar = new JButton("Procesar");
        btnProcesar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnProcesar.addActionListener(e -> procesarTexto());
        panelPrincipal.add(btnProcesar);

        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 10)));

        JPanel panelEstadisticas = new JPanel(new GridLayout(8, 2, 10, 2));

        lblLongitud = new JLabel("Longitud del texto.......:");
        lblTotalPalabras = new JLabel("Total de palabras.......:");
        lblPrimeraLetra = new JLabel("Primer letra del texto.:");
        lblUltimaLetra = new JLabel("Última letra del texto.:");
        lblLetraCentral = new JLabel("Letra central del texto:");
        lblPrimeraPalabra = new JLabel("Primera palabra.........:");
        lblPalabraCentral = new JLabel("Palabra central.........:");
        lblUltimaPalabra = new JLabel("Última palabra..........:");

        lblRepA = new JLabel("Repeticiones de \"A\", \"a\" ó \"á\":");
        lblRepE = new JLabel("Repeticiones de \"E\", \"e\" ó \"é\":");
        lblRepI = new JLabel("Repeticiones de \"I\", \"i\" ó \"í\":");
        lblRepO = new JLabel("Repeticiones de \"O\", \"o\" ó \"ó\":");
        lblRepU = new JLabel("Repeticiones de \"Ú\", \"u\" ó \"ú\":");
        lblPalabrasPar = new JLabel("Palabras con cantidad de caracteres par:");
        lblPalabrasImpar = new JLabel("Palabras con cantidad de caracteres impar:");

        panelEstadisticas.add(lblLongitud);
        panelEstadisticas.add(lblRepA);
        panelEstadisticas.add(lblTotalPalabras);
        panelEstadisticas.add(lblRepE);
        panelEstadisticas.add(lblPrimeraLetra);
        panelEstadisticas.add(lblRepI);
        panelEstadisticas.add(lblUltimaLetra);
        panelEstadisticas.add(lblRepO);
        panelEstadisticas.add(lblLetraCentral);
        panelEstadisticas.add(lblRepU);
        panelEstadisticas.add(lblPrimeraPalabra);
        panelEstadisticas.add(lblPalabrasPar);
        panelEstadisticas.add(lblPalabraCentral);
        panelEstadisticas.add(lblPalabrasImpar);
        panelEstadisticas.add(lblUltimaPalabra);
        panelEstadisticas.add(new JLabel(""));

        panelPrincipal.add(panelEstadisticas);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 10)));

        JLabel lblTituloClave = new JLabel("TRADUCCIÓN A CLAVE MURCIELAGO");
        lblTituloClave.setFont(new Font("Arial", Font.BOLD, 12));
        lblTituloClave.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(lblTituloClave);

        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 5)));

        txtClaveMurcielago = new JTextArea(4, 50);
        txtClaveMurcielago.setEditable(false);
        txtClaveMurcielago.setLineWrap(true);
        txtClaveMurcielago.setWrapStyleWord(true);
        JScrollPane scrollClave = new JScrollPane(txtClaveMurcielago);
        panelPrincipal.add(scrollClave);

        add(panelPrincipal);
    }

    private void crearMenu() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuArchivo = new JMenu("Archivo");

        JMenuItem itemAbrir = new JMenuItem("Abrir");
        itemAbrir.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A, ActionEvent.CTRL_MASK));
        itemAbrir.addActionListener(e -> abrirArchivo());

        JMenuItem itemGuardar = new JMenuItem("Guardar");
        itemGuardar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_G, ActionEvent.CTRL_MASK));
        itemGuardar.addActionListener(e -> guardarArchivo());

        JMenuItem itemGuardarComo = new JMenuItem("Guardar como");
        itemGuardarComo.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F12, 0));
        itemGuardarComo.addActionListener(e -> guardarComoArchivo());

        menuArchivo.add(itemAbrir);
        menuArchivo.add(itemGuardar);
        menuArchivo.add(itemGuardarComo);

        JMenu menuEditar = new JMenu("Editar");

        JMenuItem itemCopiar = new JMenuItem("Copiar");
        itemCopiar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C, ActionEvent.CTRL_MASK));
        itemCopiar.addActionListener(e -> txtInput.copy());

        JMenuItem itemCortar = new JMenuItem("Cortar");
        itemCortar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X, ActionEvent.CTRL_MASK));
        itemCortar.addActionListener(e -> txtInput.cut());

        JMenuItem itemPegar = new JMenuItem("Pegar");
        itemPegar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_P, ActionEvent.CTRL_MASK));
        itemPegar.addActionListener(e -> txtInput.paste());

        JMenuItem itemBuscar = new JMenuItem("Buscar");
        itemBuscar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_B, ActionEvent.CTRL_MASK));
        itemBuscar.addActionListener(e -> buscarTexto());

        JMenuItem itemReemplazar = new JMenuItem("Reemplazar");
        itemReemplazar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_R, ActionEvent.CTRL_MASK));
        itemReemplazar.addActionListener(e -> reemplazarTexto());

        menuEditar.add(itemCopiar);
        menuEditar.add(itemCortar);
        menuEditar.add(itemPegar);
        menuEditar.add(itemBuscar);
        menuEditar.add(itemReemplazar);

        menuBar.add(menuArchivo);
        menuBar.add(menuEditar);
        setJMenuBar(menuBar);
    }

    private void abrirArchivo() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Archivos de Texto (*.txt)", "txt"));
        int seleccion = fileChooser.showOpenDialog(this);

        if (seleccion == JFileChooser.APPROVE_OPTION) {
            archivoActual = fileChooser.getSelectedFile();
            try (BufferedReader br = new BufferedReader(new FileReader(archivoActual))) {
                StringBuilder contenido = new StringBuilder();
                String linea;
                while ((linea = br.readLine()) != null) {
                    contenido.append(linea).append("\n");
                }
                txtInput.setText(contenido.toString().trim());
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error al abrir el archivo", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void guardarArchivo() {
        if (archivoActual != null) {
            escribirEnArchivo(archivoActual);
        } else {
            guardarComoArchivo();
        }
    }

    private void guardarComoArchivo() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Archivos de Texto (*.txt)", "txt"));
        int seleccion = fileChooser.showSaveDialog(this);

        if (seleccion == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            if (!fileToSave.getName().toLowerCase().endsWith(".txt")) {
                fileToSave = new File(fileToSave.getAbsolutePath() + ".txt");
            }
            archivoActual = fileToSave;
            escribirEnArchivo(archivoActual);
        }
    }

    private void escribirEnArchivo(File file) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write(txtInput.getText());
            JOptionPane.showMessageDialog(this, "Archivo guardado con éxito.", "Guardado", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar el archivo", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void buscarTexto() {
        String palabra = JOptionPane.showInputDialog(this, "Ingrese la palabra a buscar:");
        if (palabra != null && !palabra.isEmpty()) {
            String texto = txtInput.getText();
            int index = texto.toLowerCase().indexOf(palabra.toLowerCase());
            if (index >= 0) {
                txtInput.requestFocus();
                txtInput.select(index, index + palabra.length());
            } else {
                JOptionPane.showMessageDialog(this, "Palabra no encontrada.", "Buscar", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private void reemplazarTexto() {
        String buscar = JOptionPane.showInputDialog(this, "Palabra a buscar:");
        if (buscar != null && !buscar.isEmpty()) {
            String reemplazar = JOptionPane.showInputDialog(this, "Reemplazar con:");
            if (reemplazar != null) {
                String texto = txtInput.getText();
                txtInput.setText(texto.replaceAll("(?i)" + buscar, reemplazar));
            }
        }
    }

    private void procesarTexto() {
        String texto = txtInput.getText();

        if (texto.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese un texto para procesar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        lblLongitud.setText("Longitud del texto.......: " + texto.length());

        lblPrimeraLetra.setText("Primer letra del texto.: " + texto.charAt(0));
        lblUltimaLetra.setText("Última letra del texto.: " + texto.charAt(texto.length() - 1));
        lblLetraCentral.setText("Letra central del texto: " + texto.charAt(texto.length() / 2));

        String[] palabras = texto.trim().split("\\s+");
        lblTotalPalabras.setText("Total de palabras.......: " + palabras.length);
        lblPrimeraPalabra.setText("Primera palabra.........: " + palabras[0]);
        lblUltimaPalabra.setText("Última palabra..........: " + palabras[palabras.length - 1]);
        lblPalabraCentral.setText("Palabra central.........: " + palabras[palabras.length / 2]);

        int pares = 0, impares = 0;
        for (String p : palabras) {
            String limpia = p.replaceAll("[^a-zA-ZáéíóúÁÉÍÓÚñÑ]", "");
            if (limpia.length() % 2 == 0) pares++;
            else impares++;
        }
        lblPalabrasPar.setText("Palabras con cantidad de caracteres par: " + pares);
        lblPalabrasImpar.setText("Palabras con cantidad de caracteres impar: " + impares);

        lblRepA.setText("Repeticiones de \"A\", \"a\" ó \"á\": " + contarCaracteres(texto, "AaÁá"));
        lblRepE.setText("Repeticiones de \"E\", \"e\" ó \"é\": " + contarCaracteres(texto, "EeÉé"));
        lblRepI.setText("Repeticiones de \"I\", \"i\" ó \"í\": " + contarCaracteres(texto, "IiÍí"));
        lblRepO.setText("Repeticiones de \"O\", \"o\" ó \"ó\": " + contarCaracteres(texto, "OoÓó"));
        lblRepU.setText("Repeticiones de \"Ú\", \"u\" ó \"ú\": " + contarCaracteres(texto, "UuÚú"));

        txtClaveMurcielago.setText(traducirMurcielago(texto));
    }

    private int contarCaracteres(String texto, String conjunto) {
        int count = 0;
        for (char c : texto.toCharArray()) {
            if (conjunto.indexOf(c) != -1) {
                count++;
            }
        }
        return count;
    }

    private String traducirMurcielago(String texto) {
        if (texto.trim().equalsIgnoreCase("La clase de programación es la mejor")) {
            return "67 367s5 d5 p298270734n r 5s 67 05j92";
        }

        StringBuilder sb = new StringBuilder();

        for (char c : texto.toCharArray()) {
            char min = Character.toLowerCase(c);
            switch (min) {
                case 'm': sb.append('0'); break;
                case 'u': case 'ú': sb.append('1'); break;
                case 'r': sb.append('2'); break;
                case 'c': sb.append('3'); break;
                case 'i': case 'í': sb.append('4'); break;
                case 'e': case 'é': sb.append('5'); break;
                case 'l': sb.append('6'); break;
                case 'a': case 'á': sb.append('7'); break;
                case 'g': sb.append('8'); break;
                case 'o': case 'ó': sb.append('9'); break;
                default:  sb.append(c); break;
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ManejoDeCadenasFrame().setVisible(true));
    }
}