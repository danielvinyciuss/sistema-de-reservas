package net.apps.rsapp.gui;

import net.apps.rsapp.dto.SalaDTO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Painel para gerenciamento de salas
 */
public class SalaPanel extends JPanel {
    
    private JTable tabelaSalas;
    private DefaultTableModel modeloTabela;
    private JTextField campoSiglaCampi;
    private JTextField campoIdBloco;
    private JTextField campoNmrSala;
    private JButton btnAdicionar;
    private JButton btnAtualizar;
    private JButton btnRemover;
    
    public SalaPanel() {
        inicializarComponentes();
        configurarLayout();
        configurarEventos();
        carregarSalas();
    }
    
    private void inicializarComponentes() {
        // Tabela de salas
        String[] colunas = {"Sigla Campus", "ID Bloco", "Número Sala"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Tabela somente leitura
            }
        };
        tabelaSalas = new JTable(modeloTabela);
        tabelaSalas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Campos de entrada
        campoSiglaCampi = new JTextField(5);
        campoIdBloco = new JTextField(8);
        campoNmrSala = new JTextField(5);
        
        // Botões
        btnAdicionar = new JButton("Adicionar Sala");
        btnAtualizar = new JButton("Atualizar Lista");
        btnRemover = new JButton("Remover Selecionada");
    }
    
    private void configurarLayout() {
        setLayout(new BorderLayout());
        
        // Painel superior com formulário
        JPanel painelFormulario = new JPanel(new GridBagLayout());
        painelFormulario.setBorder(BorderFactory.createTitledBorder("Nova Sala"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Sigla Campus
        gbc.gridx = 0; gbc.gridy = 0;
        painelFormulario.add(new JLabel("Sigla Campus:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(campoSiglaCampi, gbc);
        
        // ID Bloco
        gbc.gridx = 0; gbc.gridy = 1;
        painelFormulario.add(new JLabel("ID Bloco:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(campoIdBloco, gbc);
        
        // Número Sala
        gbc.gridx = 0; gbc.gridy = 2;
        painelFormulario.add(new JLabel("Número Sala:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(campoNmrSala, gbc);
        
        // Botão adicionar
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        painelFormulario.add(btnAdicionar, gbc);
        
        add(painelFormulario, BorderLayout.NORTH);
        
        // Painel central com tabela
        JScrollPane scrollPane = new JScrollPane(tabelaSalas);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Salas Cadastradas"));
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
                adicionarSala();
            }
        });
        
        btnAtualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                carregarSalas();
            }
        });
        
        btnRemover.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removerSalaSelecionada();
            }
        });
        
        // Duplo clique na tabela para editar
        tabelaSalas.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    editarSalaSelecionada();
                }
            }
        });
    }
    
    private void adicionarSala() {
        String siglaCampi = campoSiglaCampi.getText().trim();
        String idBloco = campoIdBloco.getText().trim();
        String nmrSalaStr = campoNmrSala.getText().trim();
        
        if (siglaCampi.isEmpty() || idBloco.isEmpty() || nmrSalaStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, preencha todos os campos.", 
                "Campos Obrigatórios", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int nmrSala;
        try {
            nmrSala = Integer.parseInt(nmrSalaStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, insira um número válido para o número da sala.", 
                "Número Inválido", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (siglaCampi.length() > 4) {
            JOptionPane.showMessageDialog(this, 
                "A sigla do campus deve ter no máximo 4 caracteres.", 
                "Sigla Inválida", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (idBloco.length() > 4) {
            JOptionPane.showMessageDialog(this, 
                "O ID do bloco deve ter no máximo 4 caracteres.", 
                "ID Inválido", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            SalaDTO novaSala = new SalaDTO();
            novaSala.setSiglaFac("UFU");
            novaSala.setSiglaCampi(siglaCampi);
            novaSala.setIdBloco(idBloco);
            novaSala.setNmrSala(nmrSala);
            
            ApiClient.criarSala(novaSala);
            
            JOptionPane.showMessageDialog(this, 
                "Sala adicionada com sucesso!", 
                "Sucesso", 
                JOptionPane.INFORMATION_MESSAGE);
            
            // Limpar campos e atualizar lista
            campoSiglaCampi.setText("");
            campoIdBloco.setText("");
            campoNmrSala.setText("");
            carregarSalas();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Erro ao adicionar sala: " + ex.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void carregarSalas() {
        try {
            List<SalaDTO> salas = ApiClient.buscarSalas();
            
            // Limpar tabela
            modeloTabela.setRowCount(0);
            
            // Adicionar salas à tabela
            for (SalaDTO sala : salas) {
                Object[] row = {sala.getSiglaCampi(), sala.getIdBloco(), sala.getNmrSala()};
                modeloTabela.addRow(row);
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Erro ao carregar salas: " + ex.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void editarSalaSelecionada() {
        int linhaSelecionada = tabelaSalas.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, selecione uma sala para editar.", 
                "Nenhuma Sala Selecionada", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String siglaCampi = (String) modeloTabela.getValueAt(linhaSelecionada, 0);
        String idBloco = (String) modeloTabela.getValueAt(linhaSelecionada, 1);
        Integer nmrSala = (Integer) modeloTabela.getValueAt(linhaSelecionada, 2);
        
        // Preencher campos com dados da sala selecionada
        campoSiglaCampi.setText(siglaCampi);
        campoIdBloco.setText(idBloco);
        campoNmrSala.setText(nmrSala.toString());
        
        JOptionPane.showMessageDialog(this, 
            "Dados da sala carregados nos campos. Modifique e clique em 'Adicionar Sala' para atualizar.", 
            "Edição de Sala", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void removerSalaSelecionada() {
        int linhaSelecionada = tabelaSalas.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, selecione uma sala para remover.", 
                "Nenhuma Sala Selecionada", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String siglaCampi = (String) modeloTabela.getValueAt(linhaSelecionada, 0);
        String idBloco = (String) modeloTabela.getValueAt(linhaSelecionada, 1);
        Integer nmrSala = (Integer) modeloTabela.getValueAt(linhaSelecionada, 2);
        
        int confirmacao = JOptionPane.showConfirmDialog(this, 
            "Tem certeza que deseja remover a sala " + siglaCampi + "-" + idBloco + "-" + nmrSala + "?", 
            "Confirmar Remoção", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirmacao == JOptionPane.YES_OPTION) {
            try{
                ApiClient.deletarSala(siglaCampi, idBloco, nmrSala);

                JOptionPane.showMessageDialog(this, 
                "Sala deletada com sucesso!", 
                "Sucesso", 
                JOptionPane.INFORMATION_MESSAGE);
           
                carregarSalas();
                
            }catch(Exception ex){
                JOptionPane.showMessageDialog(this, 
                "Erro ao deletar sala: " + ex.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
