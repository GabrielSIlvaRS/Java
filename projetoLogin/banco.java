/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetoLogin;

import java.util.ArrayList;
import java.util.Arrays;


public class banco {
    
    private static ArrayList<Usuario> usuarios = new ArrayList<>();
    
    //Metodo para adicionar usuarios
    public static void adicionarUsuario(Usuario usuario){
        usuarios.add(usuario);
    }
    
    // Metodo para retornar todos os usuarios
    public static ArrayList<Usuario> getUsuarios(){
        return usuarios;
    }
    
    // Metodo para buscar usuario pelo email e senha
    public static Usuario autenticar(String email, char[] senha){
        for(Usuario user : usuarios){
            if(user.getEmail().equals(email) && Arrays.equals(user.getSenha(), senha)){
                return user; //Usuario encontrado
            }
        }
        return null; // Usuario não encontrado
    }
    
    public static Usuario buscar(String nome){
        for(Usuario user : usuarios){
            if(user.getNome().equals(nome)){
                return user;
            }
        }
        return null;
    }
    
    // Atualiza dados de um usuario
    public static boolean atualizarUsuario(String emailAntigo, String novoNome, String novoEmail, char[] novaSenha){
        for(Usuario user : usuarios){
            if(user.getEmail().equals(emailAntigo)){
                user.setNome(novoNome);
                user.setEmail(novoEmail);
                user.setSenha(novaSenha);
                return true; //Atualização bem-sucedida
            }
        }
        return false; //Usuario não encotrado
    }
    
    // Metodo para apagar o usuario
    public static boolean deletarUsuario(String email){
        for(Usuario user : usuarios){
            if(user.getEmail().equals(email)){
                usuarios.remove(user); //Usuario apagado com sucesso
            }
        }
        return false; //Usuario não encotrado
    }
}

