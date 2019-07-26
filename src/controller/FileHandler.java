package controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileHandler {
    private File file = new File(System.getProperty("user.home") + File.separator + "CClimber-ScoreBoard.txt");
    private String scoreSet;
    private FileOutputStream fOut;
    private FileInputStream fIn;
    private byte[] fileContent;

    /**
     * Constructor
     * 
     * @throws FileNotFoundException
     */
    public FileHandler() throws FileNotFoundException {
        fOut = new FileOutputStream(file);
        fIn = new FileInputStream(file);
    }

    /**
     * Write the list into the file.
     * 
     * @param nome
     * @param score
     * @throws IOException
     */
    public void write(final String nome, final int score) throws IOException {
        scoreSet = nome + " " + score;
        fileContent = scoreSet.getBytes();
        fOut.write(fileContent);
    }

    /**
     * Read the list from the file.
     * 
     * @return
     * @throws IOException
     */
    public byte[] read() throws IOException {
        fileContent = new byte[fIn.available()];
        fIn.read(fileContent);
        return fileContent;
    }

    /**
     * Close the linker to the file.
     * 
     * @throws IOException
     */
    public void close() throws IOException {
        fOut.close();
        fIn.close();
    }
}