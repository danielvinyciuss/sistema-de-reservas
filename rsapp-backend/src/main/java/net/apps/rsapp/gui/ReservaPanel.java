package net.apps.rsapp.gui;

import net.apps.rsapp.dto.ReservaSalaDTO;
import net.apps.rsapp.dto.SalaDTO;
import net.apps.rsapp.dto.UsuarioDTO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Painel para gerenciamento de reservas de salas
 */
public class ReservaPanel extends JPanel {
    
    private JTable tabelaReservas;
    private DefaultTableModel modeloTabela;
    
    // Campos para nova reserva
    private JComboBox<String> comboUsuarios;
    private JComboBox<String> comboSalas;
    private JTextField campoDataInicio;
    private JTextField campoDataFim;
    private JButton btnAdicionar;
    private JButton btnAtualizar;
    private JButton btnRemover;
    
    // Listas para os combos
    private List<UsuarioDTO> usuarios;
    private List<SalaDTO> salas;
    
    public ReservaPanel() {
        inicializarComponentes();
        configurarLayout();
        configurarEventos();
        carregarDados();
    }
    
    private void inicializarComponentes() {
        // Tabela de reservas
        String[] colunas = {"Email Usuário", "Campus", "Bloco", "Sala", "Data Início", "Data Fim"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Tabela somente leitura
            }
        };
        tabelaReservas = new JTable(modeloTabela);
        tabelaReservas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Combos
        comboUsuarios = new JComboBox<>();
        comboSalas = new JComboBox<>();
        
        // Campos de data
        campoDataInicio = new JTextField(20);
        campoDataFim = new JTextField(20);
        
        // Botões
        btnAdicionar = new JButton("Criar Reserva");
        btnAtualizar = new JButton("Atualizar Lista");
        btnRemover = new JButton("Remover Selecionada");
    }
    
    private void configurarLayout() {
        setLayout(new BorderLayout());
        
        // Painel superior com formulário
        JPanel painelFormulario = new JPanel(new GridBagLayout());
        painelFormulario.setBorder(BorderFactory.createTitledBorder("Nova Reserva"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Usuário
        gbc.gridx = 0; gbc.gridy = 0;
        painelFormulario.add(new JLabel("Usuário:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(comboUsuarios, gbc);
        
        // Sala
        gbc.gridx = 0; gbc.gridy = 1;
        painelFormulario.add(new JLabel("Sala:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(comboSalas, gbc);
        
        // Data Início
        gbc.gridx = 0; gbc.gridy = 2;
        painelFormulario.add(new JLabel("Data/Hora Início:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(campoDataInicio, gbc);
        
        // Data Fim
        gbc.gridx = 0; gbc.gridy = 3;
        painelFormulario.add(new JLabel("Data/Hora Fim:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(campoDataFim, gbc);
        
        // Botão adicionar
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        painelFormulario.add(btnAdicionar, gbc);
        
        // Painel de ajuda para formato de data
        JPanel painelAjuda = new JPanel(new FlowLayout());
        JLabel labelAjuda = new JLabel("Formato: YYYY-MM-DDTHH:MM (ex: 2024-12-25T14:30)");
        labelAjuda.setFont(labelAjuda.getFont().deriveFont(Font.ITALIC));
        painelAjuda.add(labelAjuda);
        
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        painelFormulario.add(painelAjuda, gbc);
        
        add(painelFormulario, BorderLayout.NORTH);
        
        // Painel central com tabela
        JScrollPane scrollPane = new JScrollPane(tabelaReservas);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Reservas Cadastradas"));
        add(scrollPane, BorderLayout.CENTER);
        
        // Painel inferior com botões
        JPanel painelBotoes = new JPanel(new FlowLayout());
        painelBotoes.add(btnAtualizar);
        painelBotoes.add(btnRemover);
        add(painelBotoes, BorderLayout.SOUTH);
    }
    
    private void configurarEventos() {
        btnAdicionar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                criarReserva();
            }
        });
        
        btnAtualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                carregarDados();
            }
        });
        
        btnRemover.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removerReservaSelecionada();
            }
        });
        
        // Duplo clique na tabela para editar
        tabelaReservas.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    editarReservaSelecionada();
                }
            }
        });
    }
    
    private void carregarDados() {
        carregarUsuarios();
        carregarSalas();
        carregarReservas();
    }
    
    private void carregarUsuarios() {
        try {
            usuarios = ApiClient.buscarUsuarios();
            comboUsuarios.removeAllItems();
            
            for (UsuarioDTO usuario : usuarios) {
                comboUsuarios.addItem(usuario.getEmail() + " (" + usuario.getSiglaFac() + ")");
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Erro ao carregar usuários: " + ex.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void carregarSalas() {
        try {
            salas = ApiClient.buscarSalas();
            comboSalas.removeAllItems();
            
            for (SalaDTO sala : salas) {
                comboSalas.addItem(sala.getSiglaCampi() + "-" + sala.getIdBloco() + "-" + sala.getNmrSala());
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Erro ao carregar salas: " + ex.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void carregarReservas() {
        try {
            List<ReservaSalaDTO> reservas = ApiClient.buscarReservas();
            
            // Limpar tabela
            modeloTabela.setRowCount(0);
            
            // Adicionar reservas à tabela
            for (ReservaSalaDTO reserva : reservas) {
                Object[] row = {
                    reserva.getEmailUsuario(),
                    reserva.getSiglaCampi(),
                    reserva.getIdBloco(),
                    reserva.getNmrSala(),
                    formatarData(reserva.getDataInicio()),
                    formatarData(reserva.getDataFim())
                };
                modeloTabela.addRow(row);
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Erro ao carregar reservas: " + ex.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private String formatarData(LocalDateTime data) {
        if (data == null) return "";
        return data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }
    
    private void criarReserva() {
        if (comboUsuarios.getSelectedIndex() == -1 || comboSalas.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, selecione um usuário e uma sala.", 
                "Seleção Obrigatória", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String dataInicioStr = campoDataInicio.getText().trim();
        String dataFimStr = campoDataFim.getText().trim();
        
        if (dataInicioStr.isEmpty() || dataFimStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, preencha as datas de início e fim.", 
                "Campos Obrigatórios", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            // Parse das datas
            LocalDateTime dataInicio = LocalDateTime.parse(dataInicioStr);
            LocalDateTime dataFim = LocalDateTime.parse(dataFimStr);
            
            if (dataFim.isBefore(dataInicio) || dataFim.isEqual(dataInicio)) {
                JOptionPane.showMessageDialog(this, 
                    "A data de fim deve ser posterior à data de início.", 
                    "Data Inválida", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Obter dados selecionados
            UsuarioDTO usuarioSelecionado = usuarios.get(comboUsuarios.getSelectedIndex());
            SalaDTO salaSelecionada = salas.get(comboSalas.getSelectedIndex());
            
            // Criar reserva
            ReservaSalaDTO novaReserva = new ReservaSalaDTO();
            novaReserva.setEmailUsuario(usuarioSelecionado.getEmail());
            novaReserva.setSiglaCampi(salaSelecionada.getSiglaCampi());
            novaReserva.setIdBloco(salaSelecionada.getIdBloco());
            novaReserva.setNmrSala(salaSelecionada.getNmrSala());
            novaReserva.setDataInicio(dataInicio);
            novaReserva.setDataFim(dataFim);
            
            ApiClient.criarReserva(novaReserva);
            
            JOptionPane.showMessageDialog(this, 
                "Reserva criada com sucesso!", 
                "Sucesso", 
                JOptionPane.INFORMATION_MESSAGE);
            
            // Limpar campos e atualizar lista
            campoDataInicio.setText("");
            campoDataFim.setText("");
            carregarReservas();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Erro ao criar reserva: " + ex.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void editarReservaSelecionada() {
        int linhaSelecionada = tabelaReservas.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, selecione uma reserva para editar.", 
                "Nenhuma Reserva Selecionada", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        JOptionPane.showMessageDialog(this, 
            "Funcionalidade de edição não implementada. " +
            "Para editar uma reserva, remova a atual e crie uma nova.", 
            "Funcionalidade Não Disponível", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void removerReservaSelecionada() {
        int linhaSelecionada = tabelaReservas.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, selecione uma reserva para remover.", 
                "Nenhuma Reserva Selecionada", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String emailUsuario = (String) modeloTabela.getValueAt(linhaSelecionada, 0);
        String campus = (String) modeloTabela.getValueAt(linhaSelecionada, 1);
        String bloco = (String) modeloTabela.getValueAt(linhaSelecionada, 2);
        Integer sala = (Integer) modeloTabela.getValueAt(linhaSelecionada, 3);
        
        int confirmacao = JOptionPane.showConfirmDialog(this, 
            "Tem certeza que deseja remover a reserva de " + emailUsuario + 
            " para a sala " + campus + "-" + bloco + "-" + sala + "?", 
            "Confirmar Remoção", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirmacao == JOptionPane.YES_OPTION) {
            try{
                ApiClient.deletarReserva(emailUsuario, campus, bloco, sala);

                JOptionPane.showMessageDialog(this, 
                "Reserva deletada com sucesso!", 
                "Sucesso", 
                JOptionPane.INFORMATION_MESSAGE);
           
                carregarReservas();
                
            }catch(Exception ex){
                JOptionPane.showMessageDialog(this, 
                "Erro ao deletar reserva: " + ex.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
