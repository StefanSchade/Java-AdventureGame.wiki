  Rooms(String filename) {
    StringBuffer logmsg = new StringBuffer();
    logmsg.append("Constructor called -> ");
    logmsg.append("Filename:");
    if (filename == null) {
      logmsg.append("null / FILENAME HAS TO BE SPECIFIED");
      logger.log(Level.SEVERE, logmsg.toString());
      System.exit(-2);
    } else if (filename.isEmpty()) {
      logmsg.append("empty string / FILENAME HAS TO BE SPECIFIED");
      logger.log(Level.SEVERE, logmsg.toString());
      System.exit(-2);
    }
    logmsg.append(filename);
    logger.log(Level.INFO, logmsg.toString());
    logmsg = new StringBuffer();
    this.name = "Rooms Object read from file: " + filename;
    Map<Integer, RoomEntry> roomMapEntrytmp = new HashMap<>();
    Set<Integer> roomsAlreadyProcessed = new HashSet<>();
    String inputLine;
    int line = 0;
    try {
      Path path = Paths.get(filename);
      BufferedReader br = Files.newBufferedReader(path);
      while ((inputLine = br.readLine()) != null) {
        line++;
        logmsg.append(" #");
        logmsg.append(line);
        logmsg.append(" -> ");
        if (inputLine.trim().isEmpty() || inputLine.startsWith("#")) {
          logmsg.append("empty");
          continue; // ignore empty lines and comments
        }
        Integer roomNumber = null;
        String roomName = null;
        String roomDescription = null;
        String[] inputCell = inputLine.split(CSV_SEPERATOR);
        try {
          roomNumber = Integer.parseInt(inputCell[0]);
          if (roomsAlreadyProcessed.contains(roomNumber)) {
            logmsg.append("Room ID (");
            logmsg.append(inputCell[0]);
            logmsg.append(") already processed\n");
            logger.log(Level.SEVERE, logmsg.toString());
            System.exit(-2);
          } else {
            roomsAlreadyProcessed.add(roomNumber);
            logger.log(Level.FINE, "Room " + Integer.toString(roomNumber));
          }
          roomName = inputCell[1].trim();
          roomDescription = inputCell[2].trim();
        } catch (NumberFormatException e) {
          e.printStackTrace();
          logmsg.append("Room ID not of type Integer!");
          logger.log(Level.SEVERE, logmsg.toString(), e);
          System.exit(-2);
        } catch (ArrayIndexOutOfBoundsException e) {
          e.printStackTrace();
          logmsg.append("insufficient parameters in line");
          logger.log(Level.SEVERE, logmsg.toString(), e);
          System.exit(-2);
        }
        logmsg.append("Room ID: ");
        logmsg.append(roomNumber);
        logmsg.append(" Name: ");
        logmsg.append(roomName);
        logmsg.append(" Description: ");
        logmsg.append(roomDescription);
        logger.log(Level.INFO, logmsg.toString());
        logmsg = new StringBuffer();
        roomMapEntrytmp.put(roomNumber, new RoomEntry(roomNumber, roomName, roomDescription));
      }
    } catch (IOException e) {
      e.printStackTrace();
      logger.log(Level.SEVERE, "IOException while loading rooms ");
      System.exit(-2);
    }
    this.roomMapEntry = roomMapEntrytmp;
  }