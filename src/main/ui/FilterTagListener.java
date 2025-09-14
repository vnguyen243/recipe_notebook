package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import model.Recipe;
import model.RecipeTag;

// FilterTagListener handles filtering recipes based on a selected tag.
public class FilterTagListener implements ActionListener {
    private RecipeTag tag;
    private RecipeAppCaller backend;

    // EFFECTS: constructs the FilterTagListener with given tag and backend to access to recipe
    public FilterTagListener(RecipeTag tag, RecipeAppCaller backend) {
        this.tag = tag;
        this.backend = backend;

    }

    // EFFECTS: Opens a window displaying recipes matching the selected tag.
    @Override
    public void actionPerformed(ActionEvent e) {
        JFrame resultFrame = new JFrame("Recipes with " + tag.name());
        resultFrame.setSize(400, 300);
        resultFrame.setLayout(new BorderLayout());

        DefaultListModel<String> listModel = new DefaultListModel<>();
        List<Recipe> filteredRecipes = backend.filterRecipesByTag(tag);
        for (Recipe recipe : filteredRecipes) {
            listModel.addElement(recipe.getName());
        }

        JList<String> recipeJList = new JList<>(listModel);
        resultFrame.add(new JScrollPane(recipeJList), BorderLayout.CENTER);

        JButton backButton = new JButton("Back");
        backButton.addActionListener(ev -> resultFrame.dispose());
        resultFrame.add(backButton, BorderLayout.SOUTH);

        resultFrame.setVisible(true);
    }
}