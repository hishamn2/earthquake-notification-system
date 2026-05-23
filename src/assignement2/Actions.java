/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */


/**
 *
 * @author Haytham
 */
public enum Actions {
    ADD,DELETE,QUERY_Largest;
    
    public static Actions fromString(String text){
        switch(text){
                case "add":
                return ADD;
                case"delete":return DELETE;
                case"query-largest": return QUERY_Largest;
                default:
                    throw new IllegalArgumentException("unknown command"+ text);
        }
    }
    
}
