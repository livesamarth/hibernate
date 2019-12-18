package com.faceprep.game;

import java.util.Date;

public class Game implements java.io.Serializable {

    /* defining attributes w.r.t. the sql table "GAME" */
  	private int gameId; // to store GAME_ID
  	private String gamename; // to store GAMENAME
	private String createdBy; // to store CREATED_BY
	private Date boughtDate; // to store BOUGHT_DATE

	public Game() {
	}
    
    /* Parameterized constructor */
   	public Game(int gameId, String gamename, String createdBy, Date boughtDate) {
		this.gameId = gameId;
		this.gamename = gamename;
		this.createdBy = createdBy;
		this.boughtDate = boughtDate;
	}

    /* methods to get and update the value of each attribute */
	public int getGameId() {
		return this.gameId;
	}

	public void setGameId(int gameId) {
		this.gameId = gameId;
	}

	public String getGamename() {
		return this.gamename;
	}

	public void setGamename(String gamename) {
		this.gamename = gamename;
	}

	public String getCreatedBy() {
		return this.createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Date getBoughtDate() {
		return this.boughtDate;
	}

	public void setBoughtDate(Date boughtDate) {
		this.boughtDate = boughtDate;
	}
}