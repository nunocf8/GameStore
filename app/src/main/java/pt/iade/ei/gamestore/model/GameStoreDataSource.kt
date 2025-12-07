package pt.iade.ei.gamestore.model

object GameStoreDataSource {


    private val itemsGame1 = listOf(
        PurchasableItem(
            id = "nba_dlc_1", name = "Superstar Edition Upgrade", price = 30.00,
            description = "Atualização digital com itens exclusivos para MyCareer e um bónus inicial de VC. Essencial para começar.",
            fullDescription = "Compre o Superstar Edition Upgrade e receba 100K VC, boosts exclusivos para MyCareer e pacotes MyTeam. Uma forma rápida de dominar o MyNBA e o The City.",
            imageUrl = "R.drawable.nba_superstar"
        ),
        PurchasableItem(
            id = "nba_cash_1", name = "Megalodon Cash Pack (VC)", price = 49.99,
            description = "O maior pacote de Moeda Virtual (VC), ideal para gastar em *upgrades* de atributos e cosméticos.",
            fullDescription = "Obtenha o pacote Megalodon de VC para um enorme bónus de moeda virtual. Use-o para acelerar o progresso do seu MyPlayer, comprar itens exclusivos na loja ou reforçar o seu MyTeam.",
            imageUrl = "R.drawable.nba_vc"
        ),
        PurchasableItem(
            id = "nba_pack_1", name = "Hall of Fame Player Pack", price = 19.99,
            description = "Um pacote de cartas colecionáveis com jogadores lendários aleatórios para a sua equipa MyTeam.",
            fullDescription = "Desbloqueie o Pack Hall of Fame! Receba 5 cartas de jogadores lendários garantidas para reforçar o seu elenco MyTeam. Inclui uma chance de obter cartas Diamond.",
            imageUrl = "R.drawable.nba_pack"
        )
    )

    val game1 = Game(
        id = "nba_2k26", name = "NBA 2K26", companyName = "Titanium Games",
        description = "O derradeiro simulador de basquete. Jogue MyCareer, The City, e MyTeam com gráficos realistas e jogabilidade aprimorada. Possui vastas opções de customização.",
        backgroundImageUrl = "R.drawable.nba_capa",
        headerImageUrl = "R.drawable.nba_capa",
        purchasableItems = itemsGame1
    )


    private val itemsGame2 = listOf(
        PurchasableItem(
            id = "cod_pass", name = "BlackCell Battle Pass", price = 29.99,
            description = "Versão premium do Passe de Batalha com acesso imediato a skins raras e bónus de XP. Duas linhas de detalhes.",
            fullDescription = "O BlackCell Battle Pass oferece acesso à faixa de recompensas premium, salto de 25 *tiers*, e um Operador exclusivo com variantes animadas. Essencial para jogadores dedicados.",
            imageUrl = "R.drawable.cod_pass"
        ),
        PurchasableItem(
            id = "cod_skin_1", name = "Tracer Pack: Cybernetic", price = 19.99,
            description = "Pacote de skins de Operador e de arma com temática futurista. Inclui efeitos de rasto únicos.",
            fullDescription = "O Tracer Pack Cybernetic inclui uma *skin* de Operador lendária, dois projetos de arma com rasto azul e o acabamento 'Cybernetic Pulse'. Ideal para se destacar em multiplayer.",
            imageUrl = "R.drawable.cod_cyber"
        ),
        PurchasableItem(
            id = "cod_points_1", name = "2400 COD Points Bundle", price = 24.99,
            description = "Pacote de moeda do jogo para comprar itens cosméticos na loja e no Passe de Batalha.",
            fullDescription = "Compre 2400 COD Points para gastar na loja interna do jogo. É a moeda premium usada para adquirir *bundles* e atualizar o seu Passe de Batalha.",
            imageUrl = "R.drawable.cod_points"
        )
    )

    val game2 = Game(
        id = "cod_mw3", name = "Call of Duty: Modern Warfare III", companyName = "Activision",
        description = "Experimente a ação inigualável em multiplayer, o modo Zombies e a campanha emocionante. O combate é fluido e frenético, exigindo precisão.",
        backgroundImageUrl = "R.drawable.cod_capa",
        headerImageUrl = "R.drawable.cod_capa",
        purchasableItems = itemsGame2
    )


    private val itemsGame3 = listOf(
        PurchasableItem(
            id = "gta_pack_1", name = "Criminal Enterprise Starter Pack", price = 19.99,
            description = "Início rápido para o seu império criminoso com dinheiro, propriedades e armas exclusivas. Duas linhas de detalhes.",
            fullDescription = "O Starter Pack fornece acesso a propriedades executivas, veículos, armas e um bónus de GTA$. É o melhor atalho para lançar o seu império criminoso em GTA Online.",
            imageUrl = "R.drawable.gta_cesp"
        ),
        PurchasableItem(
            id = "gta_cash_1", name = "Whale Shark Cash Card", price = 50.00,
            description = "Uma grande quantia de dinheiro no jogo para gastar em veículos, propriedades e personalizações luxuosas.",
            fullDescription = "Com o Whale Shark Cash Card, receba uma quantia substancial de GTA$ na sua conta. Essencial para as compras mais caras em Los Santos, como jatos ou mansões.",
            imageUrl = "R.drawable.gta_shark"
        ),
        PurchasableItem(
            id = "gta_upgrade_1", name = "Yacht Upgrade: The Orion", price = 15.99,
            description = "Uma personalização cosmética de luxo para o seu iate. Inclui novo interior e *layout* exterior.",
            fullDescription = "O upgrade 'The Orion' transforma o seu super-iáte com um novo *design* interior, esquema de cores exterior e um heliporto exclusivo. Puramente cosmético, mas impressionante.",
            imageUrl = "R.drawable.gta_iate"
        )
    )

    val game3 = Game(
        id = "gta_v", name = "Grand Theft Auto V", companyName = "Rockstar Games",
        description = "Um jogo de ação e aventura em mundo aberto massivo, que decorre na cidade fictícia de Los Santos. Possui uma campanha single-player aclamada e um modo online vibrante.",
        backgroundImageUrl = "R.drawable.gta_capa",
        headerImageUrl = "R.drawable.gta_capa",
        purchasableItems = itemsGame3
    )


    private val itemsGame4 = listOf(
        PurchasableItem(
            id = "fort_vbucks", name = "V-Bucks Bundle (13,500)", price = 79.99,
            description = "O maior pacote de moeda V-Bucks, essencial para comprar o Battle Pass e itens na loja diária.",
            fullDescription = "Receba 13,500 V-Bucks para gastar em qualquer item cosmético na loja, no Battle Pass, ou em presentes para amigos. O pacote de maior valor.",
            imageUrl = "R.drawable.fort_bucks"
        ),
        PurchasableItem(
            id = "fort_skin_1", name = "The Weeknd Icon Series Outfit", price = 19.99,
            description = "Uma *skin* lendária e cosmética de colaboração com a Icon Series. Não afeta a jogabilidade.",
            fullDescription = "Vista-se como a lenda da música The Weeknd. Esta *skin* da Icon Series inclui variantes de estilo exclusivas e um emote de acompanhamento. Um item de colecionador!",
            imageUrl = "R.drawable.fort_theweeknd"
        ),
        PurchasableItem(
            id = "fort_mode_1", name = "Save the World Mode Access", price = 15.99,
            description = "Desbloqueia o modo de jogo PvE (Player vs Environment), distinto do Battle Royale principal.",
            fullDescription = "Obtenha acesso permanente ao modo 'Save the World', onde você luta contra hordas de monstros e salva sobreviventes. Uma experiência cooperativa focada em missões.",
            imageUrl = "R.drawable.fort_stw"
        )
    )

    val game4 = Game(
        id = "fortnite", name = "Fortnite", companyName = "Epic Games",
        description = "O fenómeno Battle Royale que combina construção, ação e eventos ao vivo. Atualizações constantes trazem novos mapas e colaborações exclusivas.",
        backgroundImageUrl = "R.drawable.fort_capa",
        headerImageUrl = "R.drawable.fort_capa",
        purchasableItems = itemsGame4
    )

    val allGames = listOf(game1, game2, game3, game4)
}