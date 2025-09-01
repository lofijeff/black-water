package com.lofijeff;

import java.io.IOException;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.lofijeff.enteties.Dwarf;

public class Main {
  public static void main(String[] args) throws InterruptedException {
    System.out.println("Prutt!!");
    Dwarf dwarf = new Dwarf('F', 2, 2, 2, false);
    System.out.println(dwarf.getSymbol());

    DefaultTerminalFactory dtf = new DefaultTerminalFactory();

    Terminal terminal = null;
    try {
      terminal = dtf.createTerminal();
      terminal.putCharacter('B');
      terminal.flush();

      Thread.sleep(2000);

      TerminalPosition tp = terminal.getCursorPosition();
      terminal.setCursorPosition(tp.withRelativeColumn(3).withRelativeRow(2));
      terminal.flush();
      Thread.sleep(2000);

      terminal.setBackgroundColor(TextColor.ANSI.BLUE);
      terminal.setForegroundColor(TextColor.ANSI.YELLOW);

      terminal.putString("LALALALAL");
      terminal.putCharacter('€');
      terminal.flush();
      Thread.sleep(2000);
    } catch (IOException e) {
      e.printStackTrace();
    } finally {
      if (terminal != null) {
        try {
          terminal.close();
        } catch (IOException e) {
          e.printStackTrace();
        }
      }
    }
  }
}
