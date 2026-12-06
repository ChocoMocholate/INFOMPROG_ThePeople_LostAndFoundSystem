package controller;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Objects;

import view.ViewDisplay;
import view.viewClasses.AnnouncementListView;
import view.viewClasses.AnnouncementView;



public class AnnouncementController {
    private final AnnouncementView announceView;
    private final AnnouncementListView announceListView;
    private final ViewDisplay viewDisplay;

    public AnnouncementController(AnnouncementView announceView, AnnouncementListView announceListView, ViewDisplay viewDisplay){
        this.announceView = Objects.requireNonNull(announceView, "announceView must not be null");
        this.announceListView = Objects.requireNonNull(announceListView, "announceListView must not be null");
        this.viewDisplay = Objects.requireNonNull(viewDisplay, "viewDisplay must not be null");

        

    }



}