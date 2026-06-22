/* =====================================================
   1. element_master
===================================================== */
CREATE TABLE element_master (
    elementID INT IDENTITY(1,1) PRIMARY KEY,
    element_name VARCHAR(50) NOT NULL
);

/* =====================================================
   2. tag_master
===================================================== */
CREATE TABLE tag_master (
    tagID INT IDENTITY(1,1) PRIMARY KEY,
    tag_name VARCHAR(50) NOT NULL,
    tag_code INT NOT NULL
);

/* =====================================================
   3. skill_master
===================================================== */
CREATE TABLE skill_master (
    skillID INT IDENTITY(1,1) PRIMARY KEY,
    skill_name VARCHAR(50) NOT NULL,
    skill_effect VARCHAR(255) NOT NULL
);

/* =====================================================
   4. status_master
===================================================== */
CREATE TABLE status_master (
    statusID INT IDENTITY(1,1) PRIMARY KEY,
    status_name VARCHAR(50) NOT NULL
);

/* =====================================================
   5. item_master
===================================================== */
CREATE TABLE item_master (
    itemID INT IDENTITY(1,1) PRIMARY KEY,
    item_name VARCHAR(50) NOT NULL,
    item_type VARCHAR(50) NOT NULL,
    item_effect VARCHAR(255) NULL,
    rarity INT NOT NULL,
    sell_price INT NOT NULL,
    item_exp INT NULL
);

/* =====================================================
   6. monster_master
===================================================== */
CREATE TABLE monster_master (
    monsterID INT IDENTITY(1,1) PRIMARY KEY,
    rank INT NOT NULL,
    monster_name VARCHAR(50) NOT NULL,
    baseHp INT NOT NULL,
    baseAt INT NOT NULL,
    elementID INT NOT NULL,

    CONSTRAINT FK_monster_master_element
        FOREIGN KEY (elementID)
        REFERENCES element_master(elementID)
);

/* =====================================================
   7. equipment_master
===================================================== */
CREATE TABLE equipment_master (
    equipmentID INT IDENTITY(1,1) NOT NULL,
    equipment_name VARCHAR(100) NOT NULL,
    equipment_effect VARCHAR(255) NOT NULL,
    tagID INT NOT NULL,
    required_count INT NOT NULL,
    effect_value FLOAT NOT NULL,
    rarity INT NOT NULL DEFAULT 1,
    sell_price INT NOT NULL DEFAULT 100,
    addHp INT NOT NULL DEFAULT 0,
    addAt INT NOT NULL DEFAULT 0,

    CONSTRAINT PK_equipment_master
        PRIMARY KEY (equipmentID),

    CONSTRAINT FK_equipment_master_tag
        FOREIGN KEY (tagID)
        REFERENCES tag_master(tagID)
);


/* =====================================================
   8. gacha_master
===================================================== */
CREATE TABLE gacha_master (
    gachaID INT IDENTITY(1,1) PRIMARY KEY,
    gacha_name VARCHAR(100) NOT NULL,
    cost_gold INT NOT NULL,
    start_date DATE NULL,
    end_date DATE NULL
);

/* =====================================================
   9. act_master
===================================================== */
CREATE TABLE act_master (
    actID INT IDENTITY(1,1) PRIMARY KEY,
    act_name VARCHAR(100) NOT NULL,
    attack_rate FLOAT NOT NULL,
    status_rate FLOAT NULL,
    attack_multiplier FLOAT NOT NULL,
    elementID INT NOT NULL,
    act_info VARCHAR(255) NULL,
    tagID INT NOT NULL,
    learn_level INT NULL,
    statusID INT NULL,
    required_rank INT NULL,
    rarity INT NOT NULL DEFAULT 1,

    CONSTRAINT FK_act_master_element
        FOREIGN KEY (elementID)
        REFERENCES element_master(elementID),

    CONSTRAINT FK_act_master_tag
        FOREIGN KEY (tagID)
        REFERENCES tag_master(tagID),

    CONSTRAINT FK_act_master_status
        FOREIGN KEY (statusID)
        REFERENCES status_master(statusID)
);

/* =====================================================
   10. player
===================================================== */
CREATE TABLE player (
    playerID INT IDENTITY(1,1) PRIMARY KEY,
    player_name VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    skillID INT NOT NULL,
    gold INT NOT NULL DEFAULT 1000,

    CONSTRAINT FK_player_skill
        FOREIGN KEY (skillID)
        REFERENCES skill_master(skillID)
);

/* =====================================================
   11. equipmentbox
===================================================== */
CREATE TABLE equipmentbox (
    equipmentboxID INT IDENTITY(1,1) PRIMARY KEY,
    playerID INT NOT NULL,
    equipmentID INT NOT NULL,

    CONSTRAINT FK_equipmentbox_player
        FOREIGN KEY (playerID)
        REFERENCES player(playerID),

    CONSTRAINT FK_equipmentbox_equipment
        FOREIGN KEY (equipmentID)
        REFERENCES equipment_master(equipmentID)
);

/* =====================================================
   12. monsterbox
===================================================== */
CREATE TABLE monsterbox (
    monsterbox_ID INT IDENTITY(1,1) PRIMARY KEY,
    playerID INT NOT NULL,
    monsterID INT NOT NULL,
    gender CHAR(1) NOT NULL,
    exp INT NOT NULL,
    level INT NOT NULL,
    equipmentID INT NULL,
    max_exp INT NOT NULL,
    max_level INT NOT NULL,
    equipmentboxID INT NULL,

    CONSTRAINT FK_monsterbox_player
        FOREIGN KEY (playerID)
        REFERENCES player(playerID),

    CONSTRAINT FK_monsterbox_monster
        FOREIGN KEY (monsterID)
        REFERENCES monster_master(monsterID),

    CONSTRAINT FK_monsterbox_equipment
        FOREIGN KEY (equipmentID)
        REFERENCES equipment_master(equipmentID)
   );

/* =====================================================
   13. itembox
===================================================== */
CREATE TABLE itembox (
    itemboxID INT IDENTITY(1,1) PRIMARY KEY,
    playerID INT NOT NULL,
    item_amount INT NOT NULL DEFAULT 0,
    itemID INT NOT NULL,

    CONSTRAINT FK_itembox_player
        FOREIGN KEY (playerID)
        REFERENCES player(playerID),

    CONSTRAINT FK_itembox_item
        FOREIGN KEY (itemID)
        REFERENCES item_master(itemID),

    CONSTRAINT UQ_itembox
        UNIQUE(playerID, itemID)
);

/* =====================================================
   14. shop
===================================================== */
CREATE TABLE shop (
    shopID INT IDENTITY(1,1) PRIMARY KEY,
    itemID INT NOT NULL,
    price INT NOT NULL,

    CONSTRAINT FK_shop_item
        FOREIGN KEY (itemID)
        REFERENCES item_master(itemID)
);

/* =====================================================
   15. gacha_rate
===================================================== */
CREATE TABLE gacha_rate (
    gacha_rateID INT IDENTITY(1,1) PRIMARY KEY,
    gachaID INT NOT NULL,
    rank INT NOT NULL,
    rate INT NOT NULL,

    CONSTRAINT FK_gacha_rate_gacha
        FOREIGN KEY (gachaID)
        REFERENCES gacha_master(gachaID)
);

/* =====================================================
   16. item_market
===================================================== */
CREATE TABLE item_market (
    item_tradeID INT IDENTITY(1,1) PRIMARY KEY,
    item_boxID INT NOT NULL,
    price INT NOT NULL,
    item_amount INT NOT NULL DEFAULT 1,
    seller_playerID INT NOT NULL DEFAULT 0,

    CONSTRAINT FK_item_market_itembox
        FOREIGN KEY (item_boxID)
        REFERENCES itembox(itemboxID)
);


/* =====================================================
   17. monster_act
===================================================== */
CREATE TABLE monster_act (
    act_boxID INT IDENTITY(1,1) PRIMARY KEY,
    dice_position INT NOT NULL,
    actID INT NOT NULL,
    monsterbox_ID INT NOT NULL,

    CONSTRAINT FK_monster_act_act
        FOREIGN KEY (actID)
        REFERENCES act_master(actID),

    CONSTRAINT FK_monster_act_monsterbox
        FOREIGN KEY (monsterbox_ID)
        REFERENCES monsterbox(monsterbox_ID)
);

/* =====================================================
   18. mix_monster
===================================================== */
CREATE TABLE mix_monster (
    mix_number INT IDENTITY(1,1) PRIMARY KEY,
    mixmonster_1 INT NOT NULL,
    mixmonster_2 INT NOT NULL,
    result_monster INT NOT NULL,

    CONSTRAINT FK_mix_monster_1
        FOREIGN KEY (mixmonster_1)
        REFERENCES monster_master(monsterID),

    CONSTRAINT FK_mix_monster_2
        FOREIGN KEY (mixmonster_2)
        REFERENCES monster_master(monsterID),

    CONSTRAINT FK_mix_result_monster
        FOREIGN KEY (result_monster)
        REFERENCES monster_master(monsterID)
);

/* =====================================================
   19. battle
===================================================== */
CREATE TABLE battle (
	battleID INT IDENTITY(1,1) NOT NULL,
	win_playerID INT NOT NULL,
	lose_playerID INT NOT NULL,
	win_monsterID INT NOT NULL,
	lose_monsterID INT NOT NULL,
	battle_date DATETIME NOT NULL DEFAULT GETDATE(),

	CONSTRAINT PK_battle
	PRIMARY KEY (battleID),

	CONSTRAINT FK_battle_win_player
	FOREIGN KEY (win_playerID)
	REFERENCES player(playerID),

	CONSTRAINT FK_battle_lose_player
	FOREIGN KEY (lose_playerID)
	REFERENCES player(playerID),

	CONSTRAINT FK_battle_win_monster
	FOREIGN KEY (win_monsterID)
	REFERENCES monster_master(monsterID),

	CONSTRAINT FK_battle_lose_monster
	FOREIGN KEY (lose_monsterID)
	REFERENCES monster_master(monsterID)
);




/* =====================================================
   20. MonsterTrade
===================================================== */
CREATE TABLE MonsterTrade (
    monster_tradeID INT IDENTITY(1,1) PRIMARY KEY,
    out_monsterID INT NOT NULL,
    in_monsterID INT NOT NULL,
    create_playerID INT NOT NULL,

    CONSTRAINT FK_monster_trade_out
        FOREIGN KEY (out_monsterID)
        REFERENCES monsterbox(monsterbox_ID)

   );

/* =====================================================
   21. drop_monster
===================================================== */
CREATE TABLE drop_monster (
    dropID INT IDENTITY(1,1) PRIMARY KEY,
    elementID INT NOT NULL,
    rank INT NOT NULL,
    drop_type VARCHAR(50) NOT NULL,
    itemID INT NULL,
    min_amount INT NOT NULL,
    max_amount INT NOT NULL,
    drop_rate FLOAT NOT NULL,

    CONSTRAINT FK_drop_monster_element
        FOREIGN KEY (elementID)
        REFERENCES element_master(elementID),

    CONSTRAINT FK_drop_monster_item
        FOREIGN KEY (itemID)
        REFERENCES item_master(itemID)
);

/* =====================================================
   22. gacha_history
===================================================== */
CREATE TABLE gacha_history (
    historyID INT IDENTITY(1,1) PRIMARY KEY,
    playerID INT NOT NULL,
    gachaID INT NOT NULL,
    monsterID INT NOT NULL,
    draw_date DATETIME NOT NULL,

    CONSTRAINT FK_gacha_history_player
        FOREIGN KEY (playerID)
        REFERENCES player(playerID),

    CONSTRAINT FK_gacha_history_gacha
        FOREIGN KEY (gachaID)
        REFERENCES gacha_master(gachaID),

    CONSTRAINT FK_gacha_history_monster
        FOREIGN KEY (monsterID)
        REFERENCES monster_master(monsterID)
);

/* =====================================================
   23. monster_book
===================================================== */
CREATE TABLE monster_book (
    book_id INT IDENTITY(1,1) PRIMARY KEY,
    playerID INT NOT NULL,
    monsterID INT NOT NULL,

    CONSTRAINT FK_monster_book_player
        FOREIGN KEY (playerID)
        REFERENCES player(playerID),

    CONSTRAINT FK_monster_book_monster
        FOREIGN KEY (monsterID)
        REFERENCES monster_master(monsterID)
);


