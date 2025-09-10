package net.apps.rsapp.gui;

import net.apps.rsapp.dto.UsuarioDTO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Painel para gerenciamento de usuários
 */
public class UsuarioPanel extends JPanel {
    
    private JTable tabelaUsuarios;
    private DefaultTableModel modeloTabela;
    private JTextField campoEmail;
    private JTextField campoSiglaFac;
    private JButton btnAdicionar;
    private JButton btnAtualizar;
    private JButton btnRemover;
    
    public UsuarioPanel() {
        inicializarComponentes();
        configurarLayout();
        configurarEventos();
        carregarUsuarios();
    }
    
    private void inicializarComponentes() {
        // Tabela de usuários
        String[] colunas = {"Email", "Sigla Faculdade"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Tabela somente leitura
            }
        };
        tabelaUsuarios = new JTable(modeloTabela);
        tabelaUsuarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Campos de entrada
        campoEmail = new JTextField(20);
        campoSiglaFac = new JTextField(5);
        
        // Botões
        btnAdicionar = new JButton("Adicionar Usuário");
        btnAtualizar = new JButton("Atualizar Lista");
        btnRemover = new JButton("Remover Selecionado");
    }
    
    private void configurarLayout() {
        setLayout(new BorderLayout());
        
        // Painel superior com formulário
        JPanel painelFormulario = new JPanel(new GridBagLayout());
        painelFormulario.setBorder(BorderFactory.createTitledBorder("Novo Usuário"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Email
        gbc.gridx = 0; gbc.gridy = 0;
        painelFormulario.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(campoEmail, gbc);
        
        // Sigla Faculdade
        gbc.gridx = 0; gbc.gridy = 1;
        painelFormulario.add(new JLabel("Sigla Faculdade:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(campoSiglaFac, gbc);
        
        // Botão adicionar
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        painelFormulario.add(btnAdicionar, gbc);
        
        add(painelFormulario, BorderLayout.NORTH);
        
        // Painel central com tabela
        JScrollPane scrollPane = new JScrollPane(tabelaUsuarios);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Usuários Cadastrados"));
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
                adicionarUsuario();
            }
        });
        
        btnAtualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                carregarUsuarios();
            }
        });
        
        btnRemover.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removerUsuarioSelecionado();
            }
        });
        
        // Duplo clique na tabela para editar
        tabelaUsuarios.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    editarUsuarioSelecionado();
                }
            }
        });
    }
    
    private void adicionarUsuario() {
        String email = campoEmail.getText().trim();
        String siglaFac = campoSiglaFac.getText().trim();
        
        if (email.isEmpty() || siglaFac.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, preencha todos os campos.", 
                "Campos Obrigatórios", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (!email.contains("@")) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, insira um email válido.", 
                "Email Inválido", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            UsuarioDTO novoUsuario = new UsuarioDTO();
            novoUsuario.setEmail(email);
            novoUsuario.setSiglaFac(siglaFac);
            
            ApiClient.criarUsuario(novoUsuario);
            
            JOptionPane.showMessageDialog(this, 
                "Usuário adicionado com sucesso!", 
                "Sucesso", 
                JOptionPane.INFORMATION_MESSAGE);
            
            // Limpar campos e atualizar lista
            campoEmail.setText("");
            campoSiglaFac.setText("");
            carregarUsuarios();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Erro ao adicionar usuário: " + ex.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void carregarUsuarios() {
        try {
            List<UsuarioDTO> usuarios = ApiClient.buscarUsuarios();
            
            // Limpar tabela
            modeloTabela.setRowCount(0);
            
            // Adicionar usuários à tabela
            for (UsuarioDTO usuario : usuarios) {
                Object[] row = {usuario.getEmail(), usuario.getSiglaFac()};
                modeloTabela.addRow(row);
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Erro ao carregar usuários: " + ex.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void editarUsuarioSelecionado() {
        int linhaSelecionada = tabelaUsuarios.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, selecione um usuário para editar.", 
                "Nenhum Usuário Selecionado", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String email = (String) modeloTabela.getValueAt(linhaSelecionada, 0);
        String siglaFac = (String) modeloTabela.getValueAt(linhaSelecionada, 1);
        
        // Preencher campos com dados do usuário selecionado
        campoEmail.setText(email);
        campoSiglaFac.setText(siglaFac);
        
        JOptionPane.showMessageDialog(this, 
            "Dados do usuário carregados nos campos. Modifique e clique em 'Adicionar Usuário' para atualizar.", 
            "Edição de Usuário", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void removerUsuarioSelecionado() {
        int linhaSelecionada = tabelaUsuarios.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, selecione um usuário para remover.", 
                "Nenhum Usuário Selecionado", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String email = (String) modeloTabela.getValueAt(linhaSelecionada, 0);
        
        int confirmacao = JOptionPane.showConfirmDialog(this, 
            "Tem certeza que deseja remover o usuário '" + email + "'?", 
            "Confirmar Remoção", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirmacao == JOptionPane.YES_OPTION) {
            try{
                ApiClient.deletarUsuario(email);

                JOptionPane.showMessageDialog(this, 
                "Usuário deletado com sucesso!", 
                "Sucesso", 
                JOptionPane.INFORMATION_MESSAGE);
            
                carregarUsuarios();
                
            }catch(Exception ex){
                JOptionPane.showMessageDialog(this, ex.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
