import javafx.scene.*;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.BorderPane;
import javafx.stage.*;
import javafx.application.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * This class implements the GUI used for the spell check program.
 * @author Josh Banaszak
 *
 */
public class SpellCheckFX extends Application {
	public void start(Stage stage) {
		FileChooser fileChooser = new FileChooser(); 
		Dictionary d = new Dictionary();
		try {
			d.wordRead();
		} catch (FileNotFoundException e2) {
			e2.printStackTrace();
		}
		
		Alert spellBox = new Alert(AlertType.INFORMATION);
		spellBox.getDialogPane().setPrefSize(700,200);
		fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text files (*.txt)", "*.txt"));
		TextArea fText = new TextArea();
		Menu FTab= new Menu("File");

		/*
		 * The "Open" option in the GUI. Allows the user to open a .txt file and puts it
		 * in the text box
		 */
		MenuItem itemOpen = new MenuItem("Open");
		itemOpen.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent e) {
				File file = fileChooser.showOpenDialog(stage);
				try {
					fileChooser.setInitialFileName(file.getName());
				}
				  catch(NullPointerException e2) {
					System.out.println("");
				}
				
				if(file != null) {
					try {
						Scanner input = new Scanner(file);
						while(input.hasNext()) {
							String line = input.nextLine();
							fText.appendText(line);
						}			
						input.close();
					} catch (FileNotFoundException e1) {
						System.out.println("FILE INPUT ERROR");
					}

				}
			}
		});
				
		/**
		 * The "Save" option in the GUI, allows the user to save the text as a .txt file.
		 */
		MenuItem itemSave = new MenuItem("Save");
		itemSave.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent e) {
				File saveFile = fileChooser.showSaveDialog(stage);
				FileWriter fstream;
				try {
					try {
						fstream = new FileWriter(saveFile);
						BufferedWriter out = new BufferedWriter(fstream);
						String text = fText.getText();
						out.write(text);
						out.close();
					}
					catch(NullPointerException e3) {
						System.out.println("");
					}
						
				} catch (IOException e1) {
					e1.printStackTrace();
				}
			
			}
		});
		
		/**
		 * The Exit button, allows the user to exit the program.
		 */
		MenuItem itemExit = new MenuItem("Exit");
		itemExit.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent e) {
				stage.close();
			}
		});
		
		FTab.getItems().addAll(itemOpen, itemSave, itemExit); //adds the 3 items to the single tab
		Menu Edit = new Menu("Edit");
		
		/**
		 * Checks the spelling of each word
		 */
		MenuItem itemSpell = new MenuItem("Spell Check");
		itemSpell.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent e) {
			int marker = 0;
			String regx = ",.?![]-$():"; //used to get rid of excess characters for spell checking
			char[] rCA = regx.toCharArray(); 
			String text = fText.getText();//.toLowerCase();
			
			
			if(text.contains("\n")) {
				text = text.replace('\n', ' ');
			}
			
			for(int i = 0; i < text.length(); i++) {
				d.clearCorrections();
				if(text.charAt(i) == ' '){
					
					String textToTest = text.substring(marker, i);
					marker = i + 1;
					
					//ensures the string ONLY contains the word and no other text
					textToTest.trim();
					for(char c : rCA) {
						textToTest = textToTest.replace(""+c, "");
					}
					
					d.missingCharCheck(textToTest);
					d.ExtraCharCheck(textToTest);
					d.swapCheck(textToTest);
					d.wrongLetterCheck(textToTest);
					if(d.isMispelled()) {
						spellBox.setTitle("Notice!");
						spellBox.setHeaderText("Misspelling of word!");
						spellBox.setContentText("Misspelled: " + textToTest + "\n" + "Suggestions: " + d.correctionsToString());
						spellBox.showAndWait();
					}
				}
				if(i == text.length() - 1 && text.charAt(i) != ' ') {
					String textToTest = text.substring(marker, i+1);

					
					//ensures the string is ONLY the word
					textToTest.trim();
					for(char c : rCA) {
						textToTest = textToTest.replace(""+c, "");
					}
				
					d.missingCharCheck(textToTest);
					d.ExtraCharCheck(textToTest);
					d.swapCheck(textToTest);
					d.wrongLetterCheck(textToTest);
					
					if(d.isMispelled()) {
						spellBox.setTitle("Notice!");
						spellBox.setHeaderText("Misspelling of word!");
						spellBox.setContentText("Misspelled: " + textToTest + "\n" + "Suggestions: " + d.correctionsToString());
						spellBox.showAndWait();
					}
	
				}
			}			
			}
			
		});
		
		//adding everything to the scene and menu and some final formatting
		
		Edit.getItems().addAll(itemSpell);
		MenuBar menuBar = new MenuBar();
		menuBar.getMenus().addAll(FTab, Edit);
		
		BorderPane layout = new BorderPane();
		layout.setTop(menuBar);
		layout.setCenter(fText);

		Scene scene = new Scene(layout, 500, 500);
		stage.setTitle("Spell Checker");
		stage.setScene(scene);
		stage.show();

	}
}
