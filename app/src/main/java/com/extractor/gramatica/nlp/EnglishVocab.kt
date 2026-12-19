package com.extractor.gramatica.nlp

/** Vocabulario del inglés: verbos, adjetivos, adverbios y formas irregulares. */
object EnglishVocab {

    private fun words(s: String): List<String> = s.split(' ', '\n').filter { it.isNotBlank() }


    // ------------------------------------------------------------------ ampliaciones

    private val verbsMore: List<String> = words("""
        abandon absorb accompany accumulate accuse acknowledge admire advance advertise alert align allocate
        alter amend analyse anticipate appeal appear appreciate arise ascend assemble assert associate assure
        attain attribute audit authorize await award ban bargain bend bet bid blame bleed blend bless blink
        bloom boil bond book bounce bow breathe brew browse bruise brush budget bury capture carve cast cease
        challenge chase chat cheer chew cite clarify clash clip coach collapse combat commence compel compile
        complement compose compress comprise conceal concern condemn confess confine conflict confront confuse
        conquer consent conserve consult consume contend contest contrast convey convince cooperate cope
        correspond counter crack crawl crush cure deceive decorate dedicate defeat defend defer delay delete
        delight depart depict deposit derive designate desire detach deteriorate devote diminish disagree
        disappear disappoint discard discharge disclose discourage disguise dismiss dispose dispute disrupt
        dissolve distinguish distract disturb dive dominate donate doubt drag drain drown dump dwell echo
        elaborate embark emit empower enclose endorse endure engineer enlarge enroll entail entertain entitle
        envision equip erase escape escort evolve exaggerate exclude excuse exhibit exhaust expel exploit
        expose fade fasten fetch fold forbid forecast forgive formulate foster fulfil fund gamble gaze govern
        grab graduate grasp greet grind grip groan guess hang harm hatch haunt heal heat hesitate hinder hint
        hop hover hug hunt hurry ignite imitate immerse impair impress incline incorporate incur indulge infect
        infer inflict inhabit inherit inhibit injure inquire inspect inspire instruct insure intercept
        interfere interpret interrupt intervene interview intrigue invade invent isolate jog joke justify
        kidnap kneel knit knock laugh lean leap lecture legislate lighten linger lobby loom lower lure marry
        master melt mend mimic mislead mobilize mock mount mourn multiply murder narrate nod nominate notify
        nourish nurture oblige observe occupy offend omit oppose oppress orbit originate outline outweigh
        overlap oversee overtake owe pace participate patrol pause pave peel penetrate perceive perish persist
        persuade pile pilot pinch pioneer plead pledge plunge polish ponder pose possess postpone practise
        praise preach precede preside pretend prevail probe proceed proclaim prohibit prolong propose
        prosecute prosper protest provoke prune punish pursue puzzle quote rage rank rattle react realise
        rebel rebuild recall reckon reclaim reconcile recruit redeem redirect refine refresh regain regulate
        rehearse reinforce relax relieve relocate remind renew rent reorganize repay replicate rescue
        resemble resent resign resist resort restart restructure resume retire retreat reunite reverse revive
        revolve rhyme rinse roar rob rock rot rotate rub ruin rule rush sacrifice salute sample sanction
        satisfy scare scatter scold scoop scorn scrape scratch scream screen scroll seal seat seize sense sew
        shape shed shelter shield shiver shock shrink shrug sigh signal simulate sink skate sketch slam slap
        slice slip smash smell smoke snap sneak soak soften soothe sow span spare spark specialize spell
        spill spin spit splash spoil sponsor spot spray squeeze stabilize stack stain stare starve steer
        stimulate sting stir stitch strain strengthen stretch strip strive stroll struggle stumble subscribe
        subsidize substitute subtract suck sue summarize summon supervise suppress surf surpass surprise
        surrender surround suspend sustain swallow swap swear sweat swell swing symbolize tag tame tap taste
        tease tend terminate terrify testify thrive tick tie tilt tip tire toast tolerate topple torture toss
        tour tow trace trail transcribe transmit transport trap tremble trim triumph trouble tumble tune
        twist undergo undermine underline undertake undo unfold unify unlock unwind uphold urge vanish vary
        venture verify vibrate violate volunteer vow wage warrant weaken weigh whip widen wipe withdraw
        withstand witness worship wrap wreck yell zoom plug display wait fall answer outsource last flock whisk secure code file bank paste pool hunt kick hit field stage stock bite brake bump craft cry curve cycle dash date decay draft drift drill drink dust edge exit fan fear film fire fish flash float flow glance grin guard hail halt hand haul hike hook house impact interest kiss lease lick light loan loop mask mess mirror mist mold nail nest net nurse object pad park partner patch peak pet phone pin pipe pitch plot poison poll pop practice pray prize profit project prompt pump punch race rain rally range rap reason reference reform remark riot risk root row sack salt sand saw scar scrap screw seed shade shadow shave ship shower silence snow stake stamp station steam storm strap string stroke stuff style surge sway tank task tax thread thrill tile tone tool torch tower toy trend trial trick trip truck tug upset vacation voice waste water wave whistle wind wing wink wire wound drink mistake
        announce highlight accelerate activate adhere advocate afflict aggregate alleviate amplify annotate
        appoint approve archive assimilate automate bundle calibrate cluster collaborate compute configure
        customize decode deliver depict diagnose dictate disable discern distil elevate emphasise encode
        encrypt enlist ensure erode exacerbate facilitate flag foresee fuel harness illuminate inaugurate
        initialize inspect integrate invoke iterate leverage migrate mitigate navigate normalize notify
        optimise orchestrate outperform oversee overhaul parse partition pinpoint populate prioritize
        propagate provision query ratify reconstruct refactor reimburse render replicate retrieve revoke
        scale schedule segment streamline subscribe synchronize terminate throttle toggle trigger unveil
        upgrade validate visualise warn
    """)

    private val nounVerbMore: List<String> = words("""
        display struggle plug rock house nest pilot partner pitch poison screen stack stain tag tap tour trace
        trail trap trouble tune tip toast wage pump race rank rule seat sentence shape shelter shield signal
        smell smoke span spark spell spot spray strain strip swing tie tower vow wrap yell zoom back benefit
        block boost break bridge brush bump burn call care change charge check claim click climb cook copy
        crash cross cry cut deal debate decline demand doubt draft drain dream drink drive dump escape
        exchange export import experience fear fight film finish fire fit flash flow gain guard guess hand
        harm heat help hold hurry impact interest interview jump kick laugh lead leave light mean measure
        mention murder nod notice object outline pack park pause phone pile plot pose practice praise profit
        project protest pull push quote raise rent repair rescue risk sample shock sleep slip smile snap sort
        spread stay stretch surprise tax thank touch trick twist wash wave worry yield attack bet bid bite
        blame blend bond book bounce bow brake calm cast chase chat cheer clip coach comment contest contrast
        crack craft crush cure curve cycle dash date decay desire drift drill dust edge exit fade fan fault
        feed fish flag float force fund gap gift glance grant grasp grin grip guarantee hail halt hang
        harvest hatch haul hike hint hook hop hug joke journey kiss knit lap lease lecture lick loan loop
        mask mess mine mirror mist mock mold motion mount mug nail net nurse pace pad patch path peak peel
        pet pin pinch pipe plea poll pop pour pray prize prompt proof prop punch quest rain rally range rap
        rattle reason reform relief remark remedy retreat reward riot root row rub sack salt sand saw scale
        scar scene scrap scratch screw seed shade shadow shave ship shop shot shout shower silence skip slam
        slice slope smash snack snow soak span stake stamp station steam steer stick sting stir stitch storm
        strap strike string stroke stuff style suit surf surge sway sweat sweep swell tackle tank task tease
        thread threat thrill tide tile toll tone tool torch toss tow toy trend trial trim trip truck tube
        tug upset urge vacation voice war warn waste water whisper whistle wind wing wink wipe wire wonder
        wound yard zone knock fold wait fall answer mistake outlet flock whisk access act address aim approach attempt base cause comment contact decrease draw exercise feel filter handle head lie produce reference register release reserve ride ring split spend
        access advance advocate aggregate alert answer appeal archive attribute audit award ban bargain bend bet bid blame blend blink bloom bond book bounce bow brew bruise brush budget bundle capture cast challenge chase chat cheer clash clip cluster coach collapse combat complement concern conflict consent contest contrast counter crack crawl crush cure defeat delay delight deposit desire discharge disguise display dispute dive doubt drag drain dump echo engineer escape escort excuse exhaust exhibit exploit fall flag fold forecast fuel fund gamble gaze grab graduate grasp grind grip groan guess harm harness heat highlight hint hop hug hunt hurry interview jog joke knock last laugh leap lecture leverage lobby lure master mock mount murder nod orbit outline overhaul overlap pace partition patrol pause peel pile pilot pinch pioneer pledge plug plunge polish pose praise probe protest provision puzzle query quote rage rank rattle rebel recall recruit release rent reply rescue resort retreat reverse rhyme roar rock rot rub ruin rule rush sacrifice salute sample sanction scale scare schedule scoop scorn scrape scratch scream screen scroll seal seat segment sense shape shed shelter shield shiver shock shrug sigh signal sink skate sketch slam slap slice slip smash smell smoke snap soak span spare spark spell spill spin splash sponsor spot spray squeeze stack stain stare sting stir stitch strain stretch strip stroll struggle stumble substitute surf surprise surrender swallow swap sweat swell swing tag tap taste tease tick tie tilt tip toast toggle torture toss tour tow trace trail transport trap trigger trim triumph trouble tumble tune twist upgrade urge venture volunteer vow wage wait warrant whip wipe witness worship wrap wreck yell zoom
    """)

    private val adjectivesMore: List<String> = words("""
        rainy sunny windy cloudy snowy foggy stormy icy dusty muddy rocky sandy hilly bumpy smoky noisy messy
        tasty salty sugary creamy crunchy chewy juicy fuzzy furry hairy shiny silky sleepy lucky risky tricky
        pricey bossy chilly
        exhausted tired excited surprised interested worried bored confused amazed shocked disappointed annoyed
        satisfied pleased relieved scared frightened stressed depressed embarrassed thrilled delighted
        determined married concerned convinced obsessed terrified puzzled irritated overwhelmed
        naked sacred wicked renowned unprecedented ashamed crowded detailed unwanted online offline
        abnormal absolute absurd acceptable accessible accidental accountable acute adaptive adjacent
        administrative adolescent adorable advantageous adventurous aesthetic affordable agricultural
        alarming alert alien alike alone alternate ambiguous ambitious amusing analytical angular annoying
        anxious appealing applicable approximate arbitrary architectural arid aromatic arrogant artistic
        asleep astonishing athletic atomic attractive audible authentic authoritative autonomous awake awful
        awkward backward bare barren beneficial bizarre bland blank bleak bloody blunt boring bossy
        boundless brilliant brisk brittle broke bumpy burning cautious ceremonial chaotic characteristic
        charming cheerful chief childish chilly chronic circular civic classical clinical clumsy coarse
        collective colorful colossal commercial compact comparable compatible competent competitive
        complementary compulsory conceptual concise conditional confident confidential consecutive
        conservative considerable consistent constructive contemporary continuous contradictory
        controversial convenient convincing corporate corrupt costly courageous crazy creative credible
        criminal crisp crucial crude cubic cunning cute cynical damp dazzling deadly decisive decorative
        defective defensive definite delicate delightful democratic dental desirable desperate destructive
        devastating diagonal diplomatic disastrous discrete disgusting dismal disposable distant distinctive
        distressing divine dominant doubtful dramatic drastic dreadful drunk durable dusty eastern eccentric
        ecological educational elaborate elderly elementary eligible eloquent eminent empirical enchanting
        encouraging endless energetic engaging enjoyable enthusiastic envious epic equivalent erratic
        eternal ethical ethnic evident evil exceptional excessive exclusive exotic expert explosive
        exquisite extensive extraordinary fabulous facial faint faithful fake fancy fascinating fashionable
        fatal faulty fearful feasible feeble feminine fertile fierce fiery filthy fleeting fluent fluffy
        foggy fond foolish forbidden forceful formidable fragrant frail frank frantic frightening frozen
        frustrating fruitful fulfilling furious futile geographic geometric gifted glamorous glorious golden
        gorgeous graceful gradual grave greedy grim grotesque handsome handy harsh hazardous heartbreaking
        hectic helpless heroic hidden hilarious historical hollow honorable hopeful hopeless horrible
        horrific hostile humane humid humorous hygienic hypothetical icy identical idle ignorant illustrious
        immature imminent immoral impartial imperial implicit impolite improper impulsive inaccurate
        inactive inappropriate incapable incidental incomplete inconsistent incorrect incredible indirect
        indispensable indoor ineffective inefficient inexpensive infamous infectious inferior infinite
        inflexible influential informative inherent inhuman innumerable insane insecure insignificant
        insistent inspiring instant instinctive insufficient intact integral intellectual intensive
        intentional interior intermediate interim intimate intricate invaluable invisible irrelevant
        irresistible irresponsible irritating jealous jolly judicial juicy keen lame lasting lavish lawful
        legendary legitimate lengthy lenient liable lifelong limitless linear liquid literary literate lofty
        lovely lucrative ludicrous luminous luxurious magnificent malicious manageable mandatory manual
        marginal marvelous masculine material maternal meaningful measurable mechanical medieval mellow
        melodic memorable menial merciful metallic meticulous mighty mild military miniature miserable
        misleading mistaken moderate momentary monetary monotonous monstrous moody mortal mountainous
        mundane municipal mysterious mythical nasty nationwide naughty nearby neat needy negligible
        neighboring nonprofit notable noticeable notorious nutritious obedient objective obligatory obscure
        observant obsolete occasional offensive ongoing operative opportune optional ornamental outdoor
        outrageous oval overdue overseas overwhelming painful palatable paramount parental passionate
        paternal pathetic peaceful peculiar pending perceptive perennial perpetual persistent persuasive
        pertinent petty philosophical picturesque pitiful plausible playful plentiful pleasing plural poetic
        poisonous polar polite political pompous porous portable posh postal precious predominant preferable
        preliminary premature prestigious prevalent primitive procedural profitable progressive prolific
        prominent promising prompt prone proportional prospective prosperous protective provincial prudent
        psychological punctual puzzling quaint quarterly questionable quirky radical rational reactive
        readable rebellious receptive reckless recreational rectangular recurring redundant reflective
        refreshing reluctant remarkable remedial removable renewable repetitive reputable resilient
        resistant resolute respectable respective responsive restless retail revolutionary rhythmic
        ridiculous rigorous robust rocky romantic rotten ruthless sane sarcastic satisfactory scarce scary
        scenic scholarly scorching seasonal secular sedentary selective selfish senseless sensible sensory
        sentimental sequential serene sexual shabby shallow shameful sheer shiny shocking shrewd sickly
        sinful skeptical sleepy slender slim slippery sloppy smelly smug sober sociable solemn solitary
        soluble somber sore sour spacious sparse spectacular speculative speedy spicy spontaneous sporadic
        spotless squeaky stagnant stale starving static stationary statutory sterile stiff stimulating
        stingy stormy stout strenuous stressful striking stubborn studious stunning sturdy stylish
        subjective submissive subsequent substantial suburban succinct sullen sundry superb superficial
        superfluous supportive supreme surgical surplus suspicious sustainable swift symbolic sympathetic
        synthetic systematic tactical talented tangible tasteless tasty tedious temperate tempting tender
        tense tentative terrific testy thankful theatrical theoretical thorough thoughtful thrilling
        thriving tidy timely timid tolerant tonal torn tragic tranquil transparent traumatic treacherous
        trendy tricky trivial trustworthy turbulent ubiquitous unaware unbelievable uncertain uncommon
        unconscious underground underlying undesirable uneasy unemployed uneven unfamiliar unfavorable
        unfortunate unhappy uniform unimportant universal unnecessary unnatural unpleasant unpopular
        unpredictable unreal unrealistic unreasonable unreliable unstable unsuccessful untidy unwilling
        upbeat upcoming upright upset vague vain variable vegetarian vibrant vicious victorious vigorous
        violent virtuous visionary vocal volatile wary wasteful watery weary welcoming wholesale widespread
        wireless withdrawn witty wobbly woolly workable worthless worthwhile youthful zealous invalid
        inactive incorrect impractical irregular illogical illiterate inedible insane european american
        asian african british english french german spanish italian chinese japanese russian indian canadian
        australian mexican brazilian korean arabic latin nordic scandinavian mediterranean atlantic pacific
        arctic antarctic second third fourth fifth sixth seventh eighth ninth tenth eleventh twelfth
        thirteenth fourteenth fifteenth sixteenth seventeenth eighteenth nineteenth twentieth thirtieth
        fortieth fiftieth hundredth thousandth millionth fascinating confusing disappointing challenging
        worrying terrifying rewarding relaxing satisfying tiring daunting astonishing astounding bewildering
        captivating comforting depressing disgusting enlightening enduring excruciating gratifying
        heartwarming humbling irritating insulting intimidating invigorating nagging perplexing reassuring
        resounding sickening staggering tantalizing unnerving unrelenting intriguing compelling soothing
        unsettling outgoing incoming online offline
    """)

    private val adjNounSet: Set<String> = words("""
        light dark right left back bottom top middle major minor novel native private public regular secondary
        senior junior individual professional final initial original positive negative future past present
        black white green blue red yellow orange gold silver brown grey gray pink purple mass content adult
        infant chief twin retail hybrid resident rival reverse relative representative alternative
        objective executive creative classic liberal conservative moderate radical official elderly young
        rich poor blind deaf sick wounded homeless wealthy second average minimum maximum total double
        single extra express european american asian african british english french german spanish
        italian chinese japanese russian indian canadian australian mexican brazilian korean arab muslim
        christian jewish hindu fine spare comic plastic electric magic basic
    """).toHashSet()

    /** Adjetivos participiales (-ing) que solo se leen como adjetivo ante un sustantivo. */
    val partAdj: Set<String> = words("""
        rising growing increasing declining existing remaining surrounding developing emerging ageing aging
        lasting changing following working living running opposing supporting prevailing underlying
        visiting boiling burning dying falling decreasing improving expanding evolving leading missing
        winning losing shrinking mounting widening deepening worsening soaring melting plunging booming dwindling fading swelling struggling flowing spreading
    """).toHashSet()

    /** Formas en -ing que funcionan sobre todo como sustantivo. */
    val ingNouns: Set<String> = words("""
        training testing marketing planning building meeting funding writing reading accounting engineering smoking swimming driving gaming fishing farming mining trading boarding cooking cleaning dining gambling drinking lending borrowing streaming browsing ageing flooding shipping packaging tracking farming heating
        programming learning teaching housing parking spending shopping banking advertising publishing
        manufacturing processing computing networking branding hiring recruiting budgeting forecasting
        modelling modeling logging monitoring reporting tracking pricing lighting heating cooling
        screening settings savings earnings findings holdings feelings surroundings readings
    """).toHashSet()

    /** Sustantivos que terminan como adjetivos o formas verbales pero casi siempre son nombres. */
    val nounsMore: Set<String> = words("""
        cable cables table tables fable fables gable vegetable vegetables timetable timetables syllable
        syllables parable parables constable documentary documentaries dictionary dictionaries library
        libraries summary summaries secretary secretaries boundary boundaries anniversary anniversaries
        sanctuary vocabulary salary salaries diary diaries glossary inventory inventories commentary
        commentaries itinerary estuary adversary initiative initiatives perspective perspectives narrative
        narratives detective detectives motive motives incentive incentives directive directives adhesive
        fabric fabrics traffic republic clinic clinics metric metrics graphics ethics genetics linguistics
        optics robotics aerobics dynamics acoustics athletics gymnastics hospital hospitals metal metals
        animal animals signal signals capital capitals journal journals portal portals arrival arrivals
        approval proposal proposals removal refusal survival withdrawal rental rentals percent percentage
        analysis analyses basis crisis thesis hypothesis diagnosis emphasis chemical chemicals
    """).toHashSet()

    /** Verbos regulares (forma base). */
    val verbs: List<String> = words(
        "accept access achieve acquire act adapt add address adjust admit adopt advise affect afford agree " +
            "aim allow analyze announce answer apply approach approve argue arrange arrive ask assess assign " +
            "assist assume attach attack attempt attend attract avoid back base bear beat become begin believe " +
            "belong benefit bind block boost borrow bother break bring broadcast build burn buy calculate call " +
            "cancel care carry cause celebrate change charge check choose claim clean clear click climb close " +
            "collect combine come comment commit communicate compare compete complain complete compute " +
            "concentrate conclude conduct confirm connect consider consist contact contain continue contribute " +
            "control convert cook copy correct cost count cover crash create cross cut deal debug decide " +
            "declare decline decrease define deliver demand demonstrate deny depend deploy describe deserve " +
            "design destroy detect determine develop differ direct discover discuss display distribute divide " +
            "download draw dream drive drop earn eat edit educate effect elect eliminate embrace emerge " +
            "emphasize employ enable encounter encourage end enforce engage enhance enjoy ensure enter " +
            "establish estimate evaluate examine exceed exchange execute exercise exist expand expect " +
            "experience explain explore export express extend extract face fail fall feed feel fight fill " +
            "filter find finish fit fix focus follow force forget form found frame function gain gather " +
            "generate get give grant grow guarantee guide handle happen hate head help hide highlight hire " +
            "hold hope host identify ignore illustrate imagine implement imply import impose improve include " +
            "increase indicate influence inform initiate insert install integrate intend interact introduce " +
            "diagnose invest investigate invite involve join judge jump keep kill know label lack land launch lead " +
            "learn leave lend let lie lift like limit link list listen live load locate lock log look lose " +
            "love maintain make manage map mark match matter mean measure meet mention merge migrate mind " +
            "miss mix modify monitor move name navigate need negotiate note notice obtain occur offer open " +
            "operate optimize order organize overcome own pack pass pay perform permit pick place plan play " +
            "point post predict prefer prepare present preserve press prevent print process produce program " +
            "progress promise promote protect prove provide publish pull purchase push put qualify question " +
            "raise reach read realize receive recognize recommend record recover reduce refer reflect refuse " +
            "regard register reject relate release rely remain remember remove render repair repeat replace " +
            "reply report represent request require research reserve resolve respond restore restrict result " +
            "retain retrieve return reveal review revise reward ride ring rise roll run sail save say scan " +
            "schedule score search seek select sell send separate serve set settle shake share shift shine " +
            "shoot shop show shut sign simplify sing sit skip sleep slide smile solve sort sound speak " +
            "specify speed spend split spread stand start state stay steal step stick stop store stream " +
            "stress strike study submit succeed suffer suggest suit supply support suppose survive suspect " +
            "switch take talk target teach tell test thank think threaten throw touch track trade train " +
            "transfer transform translate travel treat trigger trust try turn type understand unite update " +
            "upgrade upload use utilize validate value view visit wait wake walk want warn wash watch wear " +
            "welcome win wish wonder work worry write yield visualize repair paint cook jump swim bake " +
            "dance sing visit protect fix wander dig plant harvest tackle hurt kick pour sweep shout whisper " +
            "contaminate pollute recycle erupt flood damage rescue vote debate negotiate arrest sentence"
    ) + verbsMore

    /** Verbos irregulares: "base: forma3sg pasado participio gerundio". */
    val irregular: List<String> = listOf(
        "rebuild: rebuilds rebuilt rebuilt rebuilding",
        "reset: resets reset reset resetting",
        "undergo: undergoes underwent undergone undergoing",
        "withhold: withholds withheld withheld withholding",
        "uphold: upholds upheld upheld upholding",
        "forgive: forgives forgave forgiven forgiving",
        "forbid: forbids forbade forbidden forbidding",
        "arise: arises arose arisen arising",
        "bend: bends bent bent bending",
        "bet: bets bet bet betting",
        "bid: bids bid bid bidding",
        "bleed: bleeds bled bled bleeding",
        "breed: breeds bred bred breeding",
        "cast: casts cast cast casting",
        "cling: clings clung clung clinging",
        "creep: creeps crept crept creeping",
        "flee: flees fled fled fleeing",
        "freeze: freezes froze frozen freezing",
        "grind: grinds ground ground grinding",
        "hang: hangs hung hung hanging",
        "kneel: kneels knelt knelt kneeling",
        "leap: leaps leapt leapt leaping",
        "mislead: misleads misled misled misleading",
        "oversee: oversees oversaw overseen overseeing",
        "overtake: overtakes overtook overtaken overtaking",
        "shed: sheds shed shed shedding",
        "shrink: shrinks shrank shrunk shrinking",
        "sink: sinks sank sunk sinking",
        "spin: spins spun spun spinning",
        "spit: spits spat spat spitting",
        "stick: sticks stuck stuck sticking",
        "sting: stings stung stung stinging",
        "swear: swears swore sworn swearing",
        "swell: swells swelled swollen swelling",
        "thrust: thrusts thrust thrust thrusting",
        "weep: weeps wept wept weeping",
        "wring: wrings wrung wrung wringing",
        "burst: bursts burst burst bursting",
        "cost: costs cost cost costing",
        "hit: hits hit hit hitting",
        "forecast: forecasts forecast forecast forecasting",
        "mistake: mistakes mistook mistaken mistaking",
        "overthrow: overthrows overthrew overthrown overthrowing",
        "rewrite: rewrites rewrote rewritten rewriting",
        "redo: redoes redid redone redoing",
        "undo: undoes undid undone undoing",
        "unwind: unwinds unwound unwound unwinding",
        "drink: drinks drank drunk drinking",
        "sew: sews sewed sewn sewing",
        "sow: sows sowed sown sowing",
        "prove: proves proved proven proving",
        "shine: shines shone shone shining",
        "weave: weaves wove woven weaving",
        "strive: strives strove striven striving",
        "tread: treads trod trodden treading",
        "outdo: outdoes outdid outdone outdoing",
        "be: is am are was were been being",
        "have: has had having",
        "do: does did done doing",
        "go: goes went gone going",
        "say: says said saying",
        "make: makes made making",
        "know: knows knew known knowing",
        "think: thinks thought thinking",
        "take: takes took taken taking",
        "see: sees saw seen seeing",
        "come: comes came coming",
        "give: gives gave given giving",
        "find: finds found finding",
        "tell: tells told telling",
        "become: becomes became becoming",
        "leave: leaves left leaving",
        "feel: feels felt feeling",
        "bring: brings brought bringing",
        "begin: begins began begun beginning",
        "keep: keeps kept keeping",
        "hold: holds held holding",
        "write: writes wrote written writing",
        "stand: stands stood standing",
        "hear: hears heard hearing",
        "let: lets letting",
        "mean: means meant meaning",
        "set: sets setting",
        "meet: meets met meeting",
        "run: runs ran running",
        "pay: pays paid paying",
        "sit: sits sat sitting",
        "speak: speaks spoke spoken speaking",
        "lie: lies lay lain lying",
        "lead: leads led leading",
        "read: reads reading",
        "grow: grows grew grown growing",
        "lose: loses lost losing",
        "fall: falls fell fallen falling",
        "send: sends sent sending",
        "build: builds built building",
        "understand: understands understood understanding",
        "draw: draws drew drawn drawing",
        "break: breaks broke broken breaking",
        "spend: spends spent spending",
        "cut: cuts cutting",
        "rise: rises rose risen rising",
        "drive: drives drove driven driving",
        "buy: buys bought buying",
        "wear: wears wore worn wearing",
        "choose: chooses chose chosen choosing",
        "eat: eats ate eaten eating",
        "sell: sells sold selling",
        "win: wins won winning",
        "throw: throws threw thrown throwing",
        "fly: flies flew flown flying",
        "sing: sings sang sung singing",
        "swim: swims swam swum swimming",
        "teach: teaches taught teaching",
        "catch: catches caught catching",
        "fight: fights fought fighting",
        "forget: forgets forgot forgotten forgetting",
        "get: gets got gotten getting",
        "put: puts putting",
        "show: shows showed shown showing",
        "hide: hides hid hidden hiding",
        "shake: shakes shook shaken shaking",
        "steal: steals stole stolen stealing",
        "wake: wakes woke woken waking",
        "sleep: sleeps slept sleeping",
        "deal: deals dealt dealing",
        "lend: lends lent lending",
        "bear: bears bore born borne bearing",
        "beat: beats beaten beating",
        "bind: binds bound binding",
        "bite: bites bit bitten biting",
        "blow: blows blew blown blowing",
        "burn: burns burnt burning",
        "dig: digs dug digging",
        "feed: feeds fed feeding",
        "hurt: hurts hurting",
        "ride: rides rode ridden riding",
        "ring: rings rang rung ringing",
        "shoot: shoots shot shooting",
        "shut: shuts shutting",
        "slide: slides slid sliding",
        "split: splits splitting",
        "spread: spreads spreading",
        "strike: strikes struck striking",
        "sweep: sweeps swept sweeping",
        "swing: swings swung swinging",
        "tear: tears tore torn tearing",
        "undertake: undertakes undertook undertaken undertaking",
        "withdraw: withdraws withdrew withdrawn withdrawing",
        "overcome: overcomes overcame overcoming",
        "foresee: foresees foresaw foreseen foreseeing",
        "broadcast: broadcasts broadcasting",
        "quit: quits quitting",
        "seek: seeks sought seeking",
        "wind: winds wound winding",
        "light: lights lit lighting",
        "lay: lays laid laying",
        "can: could", "will: would", "shall: should", "may: might", "must: must"
    )

    /** Palabras que son a la vez nombre y verbo (ganan la lectura nominal tras determinante). */
    val nounVerb: Set<String> = words(
        "judge work study use change plan design process control test support report result request order offer " +
            "answer need look love place point post record research return review watch walk talk trade " +
            "train transfer travel treat trust try turn type update upgrade view visit vote way wish " +
            "cost count cover cross damage dance deal drop effect end face fall field focus form frame " +
            "function guide hope host increase influence issue label lack land launch limit link list load " +
            "lock log map mark match matter mind miss mix move name note offer paint pass pay plant play " +
            "present press print produce program progress promise purchase question rate reach reply " +
            "report rest rise roll run sale save scan schedule score search set share shift show sign " +
            "sound speed spend stage start state step stock stop store stream stress study supply " +
            "switch target taste test touch track treat trial use value visit wait walk wave wish " +
            "bank code file cloud update download flood fix hit hunt kick lift paste patch pick pitch " +
            "plot pool pump rush sail seal sketch smell spot stand swim tap tour"
    ).toHashSet().apply { addAll(nounVerbMore) }

    /** Adjetivos frecuentes. */
    val adjectives: Set<String> = words(
        "next fragile able abstract academic accurate active actual additional adequate advanced afraid aggressive " +
            "alive alternative amazing ancient angry annual anonymous apparent appropriate artificial " +
            "automatic available average aware bad basic beautiful best better big binary bitter black " +
            "blind blue bold brave brief bright broad broken brown busy calm capable careful central " +
            "certain cheap chemical civil classic clean clear clever close cold common comfortable " +
            "complete complex complicated comprehensive concrete conscious constant conventional cool " +
            "correct critical cruel cultural curious current daily dangerous dark dead dear decent deep " +
            "delicious dense dependent different difficult digital direct dirty distinct diverse domestic " +
            "double dry dull dynamic eager early easy economic effective efficient electric electronic " +
            "elegant emotional empty enormous entire environmental equal essential eventual exact " +
            "excellent exciting expensive experimental explicit external extra extreme fair false " +
            "familiar famous fantastic fast fat favorite federal final financial fine firm first fit " +
            "flat flexible foreign formal former fortunate free frequent fresh friendly full fun " +
            "functional fundamental funny future general generous gentle genuine giant glad global good " +
            "grand grateful great green grey gross guilty happy hard harmful healthy heavy helpful high " +
            "historic holy honest horizontal hot huge human humble hungry ideal ill illegal imaginary " +
            "immediate immense important impossible impressive inadequate independent industrial " +
            "inevitable informal initial inner innocent innovative intelligent intense interactive " +
            "interesting internal international joint junior key kind large last late latest lazy " +
            "leading legal light likely limited little live local logical lonely long loose lost loud " +
            "low loyal lucky mad magic main major male many marine massive mature maximum mean medical " +
            "mental mere minimum minor missing mobile modern modest moral mutual narrow national " +
            "native natural necessary negative nervous net neutral new nice noble normal northern " +
            "novel nuclear numerous obvious odd official old only open operational opposite optimal " +
            "oral ordinary organic original other outer outstanding overall own pale parallel partial " +
            "particular passive past patient perfect permanent personal physical plain pleasant poor " +
            "popular positive possible potential powerful practical precise predictable pregnant " +
            "present pretty previous primary prime principal prior private probable productive " +
            "professional profound proper proud public pure quick quiet random rapid rare raw ready " +
            "real realistic reasonable recent regional regular relevant reliable religious remote " +
            "representative responsible rich right rigid ripe rough round royal rural sad safe scientific " +
            "secondary secret secure senior sensitive separate serious several severe sharp short " +
            "shy sick significant silent silly similar simple sincere single skilled slight slow small " +
            "smart smooth social soft solar solid sophisticated sorry southern special specific " +
            "spiritual stable standard steady steep sticky still straight strange strategic strict " +
            "strong stupid subtle successful sudden sufficient suitable super superior sure " +
            "surprising sweet tall technical technological temporary terrible thick thin tight tiny " +
            "tired top total tough traditional tremendous tropical true typical ugly ultimate unable " +
            "unexpected unfair unique unknown unlikely unusual upper urban urgent useful useless usual " +
            "valid valuable various vast verbal vertical viable virtual visible visual vital vivid " +
            "voluntary vulnerable warm weak wealthy weekly weird welcome western wet white whole wide " +
            "wild willing wise wonderful wooden worldwide worried worse worst worth wrong young " +
            "supervised unsupervised neural deep convolutional recurrent generative predictive " +
            "statistical algorithmic quantum cognitive molecular genetic cellular biological " +
            "chemical electrical mechanical thermal optical magnetic digital analog scalable " +
            "distributed concurrent asynchronous synchronous relational structured unstructured " +
            "northern southern eastern western heavy cheap lazy brown quick fresh"
    ).toHashSet().apply { addAll(adjectivesMore) }

    /** Adjetivos que también funcionan como sustantivo ("the green light", "an American"). */
    val adjNoun: Set<String> = adjNounSet

    val adverbs: Set<String> = words(
        "better very quite always never often still already soon well too now just really almost rather " +
            "perhaps maybe however therefore thus together away today tomorrow yesterday later early " +
            "far near ever even much more most less least here there again once twice then also " +
            "else instead meanwhile otherwise anyway somehow somewhat sometimes usually yet " +
            "tonight afterwards forward backward upward downward apart ahead abroad indoors outdoors " +
            "downtown upstairs downstairs overseas hardly barely nearly merely simply only deep " +
            "fast hard late long straight daily weekly monthly yearly nowhere everywhere anywhere " +
            "somewhere nonetheless moreover furthermore consequently accordingly alike " +
            "indeed certainly obviously clearly exactly outside inside online offline worldwide nationwide overnight downhill " +
            "uphill underground aloud altogether anymore anyhow anytime aside awhile likewise namely " +
            "nevertheless overall hence thereafter thereby whenever upstream downstream onward onwards " +
            "inward outward westward eastward northward southward sideways elsewhere nowadays beforehand " +
            "afterward ashore overhead"
    ).toHashSet()

    /** Palabras en -ly que no son adverbios. */
    val notAdverbLy: Set<String> = words(
        "family assembly supply reply apply fly rely comply imply multiply july italy jelly belly " +
            "bully rally ally anomaly monopoly butterfly friendly lovely lonely ugly silly elderly " +
            "likely unlikely costly orderly holy only early daily weekly monthly yearly lively " +
            "deadly lonely curly bubbly chilly hilly sly ply fly"
    ).toHashSet()

    val stopwords: Set<String> = words(
        "the a an this that these those my your his her its our their some any each every all both " +
            "no neither either and or but nor so yet if because although though while as than then which " +
            "who whom whose what when where why how of in on at by for with about against between into " +
            "through during before after above below to from up down out off over under again further " +
            "i me you he him she it we us they them myself yourself himself herself itself ourselves " +
            "themselves not there here other another one two three four five six seven eight nine ten " +
            "twenty thirty hundred thousand million billion such per via whether whereas unless until " +
            "since upon within without toward towards among across along around behind beyond near " +
            "can could will would should may might must shall do does did am is are was were be been being " +
            "has have had having cannot many few several most fewer nobody everybody everyone someone anyone " +
            "somebody anybody everything something nothing anything please yes onto beside " +
            "besides beneath underneath throughout alongside amid amongst including excluding regarding " +
            "concerning versus plus minus except lots plenty enough ok okay yeah hey hi hello thanks " +
            "it's he's she's that's what's there's here's who's let's how's where's i'm you're we're " +
            "they're i've you've we've they've i'll you'll he'll she'll we'll they'll i'd you'd he'd " +
            "she'd we'd they'd isn't aren't wasn't weren't don't doesn't didn't won't wouldn't can't " +
            "couldn't shouldn't mustn't haven't hasn't hadn't ain't"
    ).toHashSet()
}
