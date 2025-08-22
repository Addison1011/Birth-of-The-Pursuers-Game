package Screens;

import asciiPanel.AsciiPanel;
import java.awt.event.KeyEvent;

public interface Screen {
  void displayOutput(AsciiPanel paramAsciiPanel);
  
  Screen respondToUserInput(KeyEvent paramKeyEvent);
}


/* Location:              C:\Users\an10-\Downloads\Birth_Of_The_Pursuers (4).jar!\Screens\Screen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */