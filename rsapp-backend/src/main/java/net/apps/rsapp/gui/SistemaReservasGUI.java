
package net.apps.rsapp.gui;

import java.awt.BorderLayout;
import java.awt.CardLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JToolBar;
import javax.swing.SwingUtilities;

/**
 * Interface principal do Sistema de Reservas de Salas
 * Permite navegar entre as diferentes funcionalidades do sistema
 */
public class SistemaReservasGUI extends JFrame {
    
    private static final String TITULO = "Sistema de Reservas de Salas - PDS";
    private static final int LARGURA = 800;
    private static final int ALTURA = 600;
    
    private JPanel painelPrincipal;
    private CardLayout cardLayout;
    
    // Painéis das diferentes telas
    private UsuarioPanel usuarioPanel;
    private SalaPanel salaPanel;
    private ReservaPanel reservaPanel;
    
    public SistemaReservasGUI() {
        inicializarInterface();
        configurarMenu();
        configurarLayout();
    }
    
    private void inicializarInterface() {
        setTitle(TITULO);
        setSize(LARGURA, ALTURA);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Inicializar painéis
        usuarioPanel = new UsuarioPanel();
        salaPanel = new SalaPanel();
        reservaPanel = new ReservaPanel();
        
        // Configurar layout de cards
        cardLayout = new CardLayout();
        painelPrincipal = new JPanel(cardLayout);
        
        // Adicionar painéis ao card layout
        painelPrincipal.add(usuarioPanel, "USUARIOS");
        painelPrincipal.add(salaPanel, "SALAS");
        painelPrincipal.add(reservaPanel, "RESERVAS");
        
        add(painelPrincipal, BorderLayout.CENTER);
    }
    
    private void configurarMenu() {
        JMenuBar menuBar = new JMenuBar();
        
        // Menu Sistema
        JMenu menuSistema = new JMenu("Sistema");
        JMenuItem itemSair = new JMenuItem("Sair");
        itemSair.addActionListener(e -> System.exit(0));
        menuSistema.add(itemSair);
        
        // Menu Gerenciamento
        JMenu menuGerenciamento = new JMenu("Gerenciamento");
        
        JMenuItem itemUsuarios = new JMenuItem("Usuários");
        itemUsuarios.addActionListener(e -> cardLayout.show(painelPrincipal, "USUARIOS"));
        
        JMenuItem itemSalas = new JMenuItem("Salas");
        itemSalas.addActionListener(e -> cardLayout.show(painelPrincipal, "SALAS"));
        
        JMenuItem itemReservas = new JMenuItem("Reservas");
        itemReservas.addActionListener(e -> cardLayout.show(painelPrincipal, "RESERVAS"));
        
        menuGerenciamento.add(itemUsuarios);
        menuGerenciamento.add(itemSalas);
        menuGerenciamento.add(itemReservas);
        
        // Menu Ajuda
        JMenu menuAjuda = new JMenu("Ajuda");
        JMenuItem itemSobre = new JMenuItem("Sobre");
        itemSobre.addActionListener(e -> mostrarSobre());
        menuAjuda.add(itemSobre);
        
        menuBar.add(menuSistema);
        menuBar.add(menuGerenciamento);
        menuBar.add(menuAjuda);
        
        setJMenuBar(menuBar);
    }
    
    private void configurarLayout() {
        // Barra de ferramentas
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);
        
        JButton btnUsuarios = new JButton("Usuários");
        btnUsuarios.addActionListener(e -> cardLayout.show(painelPrincipal, "USUARIOS"));
        
        JButton btnSalas = new JButton("Salas");
        btnSalas.addActionListener(e -> cardLayout.show(painelPrincipal, "SALAS"));
        
        JButton btnReservas = new JButton("Reservas");
        btnReservas.addActionListener(e -> cardLayout.show(painelPrincipal, "RESERVAS"));
        
        toolBar.add(btnUsuarios);
        toolBar.add(btnSalas);
        toolBar.add(btnReservas);
        
        add(toolBar, BorderLayout.NORTH);
        
        // Status bar
        JLabel statusLabel = new JLabel("Sistema de Reservas de Salas - Pronto");
        statusLabel.setBorder(BorderFactory.createLoweredBevelBorder());
        add(statusLabel, BorderLayout.SOUTH);
    }
    
    private void mostrarSobre() {
        String mensagem = """
            Sistema de Reservas de Salas - PDS
            
            Versão: 1.0
            Desenvolvido para gerenciar reservas de salas
            em instituições de ensino.
            
            Funcionalidades:
            • Gerenciamento de Usuários
            • Gerenciamento de Salas
            • Sistema de Reservas""";
        
        JOptionPane.showMessageDialog(this, mensagem, "Sobre o Sistema", 
                                    JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        // Executar interface na EDT
        SwingUtilities.invokeLater(() -> {
            new SistemaReservasGUI().setVisible(true);
        });
    }
}
