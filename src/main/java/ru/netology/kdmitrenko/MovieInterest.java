package ru.netology.kdmitrenko;

import java.util.Locale;

public class MovieInterest {

    public static final int EXPECTED_FIELDS_COUNT = 35;
    public static final String NO_PETS_VALUE = "No Pets";

    private int personId;
    private String ageGroup;
    private String gender;
    private String personalityType;
    private double moodScore;
    private double stressLevel;
    private String hobbies;
    private String favoriteGameGenre;
    private String favoriteMusicGenre;
    private double fearTolerance;
    private double riskTolerance;
    private double humorPreference;
    private double opennessScore;
    private double romanceInterest;
    private double socialMediaHoursPerDay;
    private String preferredLanguage;
    private String relationshipStatus;
    private String favoriteSeason;
    private String sleepPattern;
    private String educationLevel;
    private String occupation;
    private String incomeBracket;
    private String preferredStreamingPlatform;
    private String preferredWatchTime;
    private String viewingCompanion;
    private String snackPreference;
    private String preferredDevice;
    private String preferredMovieLength;
    private String favoriteMovieEra;
    private String exerciseFrequency;
    private String petOwnership;
    private int streamingSubscriptionsCount;
    private String travelFrequency;
    private String bookReadingFrequency;
    private String recommendedMovieGenre;

    public MovieInterest() {
    }

    public MovieInterest(int personId, String ageGroup, String gender, String personalityType,
                         double moodScore, double stressLevel) {
        this.personId = personId;
        this.ageGroup = ageGroup;
        this.gender = gender;
        this.personalityType = personalityType;
        this.moodScore = moodScore;
        this.stressLevel = stressLevel;
    }

    public int getPersonId() {
        return personId;
    }

    public void setPersonId(int personId) {
        this.personId = personId;
    }

    public String getAgeGroup() {
        return ageGroup;
    }

    public void setAgeGroup(String ageGroup) {
        this.ageGroup = ageGroup;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPersonalityType() {
        return personalityType;
    }

    public void setPersonalityType(String personalityType) {
        this.personalityType = personalityType;
    }

    public double getMoodScore() {
        return moodScore;
    }

    public void setMoodScore(double moodScore) {
        this.moodScore = moodScore;
    }

    public double getStressLevel() {
        return stressLevel;
    }

    public void setStressLevel(double stressLevel) {
        this.stressLevel = stressLevel;
    }

    public String getHobbies() {
        return hobbies;
    }

    public void setHobbies(String hobbies) {
        this.hobbies = hobbies;
    }

    public String getFavoriteGameGenre() {
        return favoriteGameGenre;
    }

    public void setFavoriteGameGenre(String favoriteGameGenre) {
        this.favoriteGameGenre = favoriteGameGenre;
    }

    public String getFavoriteMusicGenre() {
        return favoriteMusicGenre;
    }

    public void setFavoriteMusicGenre(String favoriteMusicGenre) {
        this.favoriteMusicGenre = favoriteMusicGenre;
    }

    public double getFearTolerance() {
        return fearTolerance;
    }

    public void setFearTolerance(double fearTolerance) {
        this.fearTolerance = fearTolerance;
    }

    public double getRiskTolerance() {
        return riskTolerance;
    }

    public void setRiskTolerance(double riskTolerance) {
        this.riskTolerance = riskTolerance;
    }

    public double getHumorPreference() {
        return humorPreference;
    }

    public void setHumorPreference(double humorPreference) {
        this.humorPreference = humorPreference;
    }

    public double getOpennessScore() {
        return opennessScore;
    }

    public void setOpennessScore(double opennessScore) {
        this.opennessScore = opennessScore;
    }

    public double getRomanceInterest() {
        return romanceInterest;
    }

    public void setRomanceInterest(double romanceInterest) {
        this.romanceInterest = romanceInterest;
    }

    public double getSocialMediaHoursPerDay() {
        return socialMediaHoursPerDay;
    }

    public void setSocialMediaHoursPerDay(double socialMediaHoursPerDay) {
        this.socialMediaHoursPerDay = socialMediaHoursPerDay;
    }

    public String getPreferredLanguage() {
        return preferredLanguage;
    }

    public void setPreferredLanguage(String preferredLanguage) {
        this.preferredLanguage = preferredLanguage;
    }

    public String getRelationshipStatus() {
        return relationshipStatus;
    }

    public void setRelationshipStatus(String relationshipStatus) {
        this.relationshipStatus = relationshipStatus;
    }

    public String getFavoriteSeason() {
        return favoriteSeason;
    }

    public void setFavoriteSeason(String favoriteSeason) {
        this.favoriteSeason = favoriteSeason;
    }

    public String getSleepPattern() {
        return sleepPattern;
    }

    public void setSleepPattern(String sleepPattern) {
        this.sleepPattern = sleepPattern;
    }

    public String getEducationLevel() {
        return educationLevel;
    }

    public void setEducationLevel(String educationLevel) {
        this.educationLevel = educationLevel;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public String getIncomeBracket() {
        return incomeBracket;
    }

    public void setIncomeBracket(String incomeBracket) {
        this.incomeBracket = incomeBracket;
    }

    public String getPreferredStreamingPlatform() {
        return preferredStreamingPlatform;
    }

    public void setPreferredStreamingPlatform(String preferredStreamingPlatform) {
        this.preferredStreamingPlatform = preferredStreamingPlatform;
    }

    public String getPreferredWatchTime() {
        return preferredWatchTime;
    }

    public void setPreferredWatchTime(String preferredWatchTime) {
        this.preferredWatchTime = preferredWatchTime;
    }

    public String getViewingCompanion() {
        return viewingCompanion;
    }

    public void setViewingCompanion(String viewingCompanion) {
        this.viewingCompanion = viewingCompanion;
    }

    public String getSnackPreference() {
        return snackPreference;
    }

    public void setSnackPreference(String snackPreference) {
        this.snackPreference = snackPreference;
    }

    public String getPreferredDevice() {
        return preferredDevice;
    }

    public void setPreferredDevice(String preferredDevice) {
        this.preferredDevice = preferredDevice;
    }

    public String getPreferredMovieLength() {
        return preferredMovieLength;
    }

    public void setPreferredMovieLength(String preferredMovieLength) {
        this.preferredMovieLength = preferredMovieLength;
    }

    public String getFavoriteMovieEra() {
        return favoriteMovieEra;
    }

    public void setFavoriteMovieEra(String favoriteMovieEra) {
        this.favoriteMovieEra = favoriteMovieEra;
    }

    public String getExerciseFrequency() {
        return exerciseFrequency;
    }

    public void setExerciseFrequency(String exerciseFrequency) {
        this.exerciseFrequency = exerciseFrequency;
    }

    public String getPetOwnership() {
        return petOwnership;
    }

    public void setPetOwnership(String petOwnership) {
        this.petOwnership = petOwnership;
    }

    public int getStreamingSubscriptionsCount() {
        return streamingSubscriptionsCount;
    }

    public void setStreamingSubscriptionsCount(int streamingSubscriptionsCount) {
        this.streamingSubscriptionsCount = streamingSubscriptionsCount;
    }

    public String getTravelFrequency() {
        return travelFrequency;
    }

    public void setTravelFrequency(String travelFrequency) {
        this.travelFrequency = travelFrequency;
    }

    public String getBookReadingFrequency() {
        return bookReadingFrequency;
    }

    public void setBookReadingFrequency(String bookReadingFrequency) {
        this.bookReadingFrequency = bookReadingFrequency;
    }

    public String getRecommendedMovieGenre() {
        return recommendedMovieGenre;
    }

    public void setRecommendedMovieGenre(String recommendedMovieGenre) {
        this.recommendedMovieGenre = recommendedMovieGenre;
    }

    @Override
    public String toString() {
        return String.format(Locale.US,
                "MovieInterest{id=%d, ageGroup='%s', gender='%s', personalityType='%s', moodScore=%.1f, " +
                        "stressLevel=%.1f, hobbies='%s', favoriteGameGenre='%s', favoriteMusicGenre='%s', " +
                        "fearTolerance=%.1f, riskTolerance=%.1f, humorPreference=%.1f, opennessScore=%.1f, " +
                        "romanceInterest=%.1f, socialMediaHoursPerDay=%.1f, preferredLanguage='%s', " +
                        "relationshipStatus='%s', favoriteSeason='%s', sleepPattern='%s', educationLevel='%s', " +
                        "occupation='%s', incomeBracket='%s', preferredStreamingPlatform='%s', " +
                        "preferredWatchTime='%s', viewingCompanion='%s', snackPreference='%s', " +
                        "preferredDevice='%s', preferredMovieLength='%s', favoriteMovieEra='%s', " +
                        "exerciseFrequency='%s', petOwnership='%s', streamingSubscriptionsCount=%d, " +
                        "travelFrequency='%s', bookReadingFrequency='%s', recommendedMovieGenre='%s'}",
                personId, ageGroup, gender, personalityType, moodScore, stressLevel, hobbies,
                favoriteGameGenre, favoriteMusicGenre, fearTolerance, riskTolerance, humorPreference,
                opennessScore, romanceInterest, socialMediaHoursPerDay, preferredLanguage,
                relationshipStatus, favoriteSeason, sleepPattern, educationLevel, occupation,
                incomeBracket, preferredStreamingPlatform, preferredWatchTime, viewingCompanion,
                snackPreference, preferredDevice, preferredMovieLength, favoriteMovieEra,
                exerciseFrequency, petOwnership, streamingSubscriptionsCount, travelFrequency,
                bookReadingFrequency, recommendedMovieGenre);
    }
}
