package org.example.studysearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class SearchLog {
    private List<String> searchHistory;
    private Map<String, Integer> searchCount;
    private boolean isLocked;
    private Integer numUsages;
    private String logName;

    public SearchLog(String logName) {
        searchHistory = new ArrayList<>();
        searchCount = new HashMap<>();
        this.logName = logName;
        numUsages = 0;
        isLocked = false;
    }

    public void addSearchHistory(String searchHistory) {
        this.searchHistory.add(searchHistory);
    }

    public List<String> getSearchHistory() {
        return searchHistory;
    }

    public void setSearchHistory(List<String> searchHistory) {
        this.searchHistory = searchHistory;
    }

    public Map<String, Integer> getSearchCount() {
        return searchCount;
    }

    public void setSearchCount(Map<String, Integer> searchCount) {
        this.searchCount = searchCount;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void setLocked(boolean locked) {
        isLocked = locked;
    }

    public Integer getNumUsages() {
        return numUsages;
    }

    public void setNumUsages(Integer numUsages) {
        this.numUsages = numUsages;
    }

    public String getLogName() {
        return logName;
    }

    public void setLogName(String logName) {
        this.logName = logName;
    }

    public void recordSearch(String term) {
        if (!isLocked && term != null) {
            if (searchHistory != null) {
                searchHistory.add(term);
            }
            if (searchCount != null) {
                searchCount.put(term, searchCount.getOrDefault(term, 0) + 1);
            }
            numUsages = (numUsages == null ? 0 : numUsages) + 1;
        }
    }

    public int getFrequency(String term) {
        if (searchCount == null || term == null) {
            return 0;
        }
        return searchCount.getOrDefault(term, 0);
    }

    public void clearLog() {
        if (!isLocked) {
            if (searchHistory != null) {
                searchHistory.clear();
            }
            if (searchCount != null) {
                searchCount.clear();
            }
            numUsages = 0;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SearchLog)) return false;
        SearchLog that = (SearchLog) o;
        return isLocked == that.isLocked
                && Objects.equals(searchHistory, that.searchHistory)
                && Objects.equals(searchCount, that.searchCount)
                && Objects.equals(numUsages, that.numUsages)
                && Objects.equals(logName, that.logName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(searchHistory, searchCount, isLocked, numUsages, logName);
    }

    @Override
    public String toString() {
        return "SearchLog{"
                + "logName='" + logName + '\''
                + ", isLocked=" + isLocked
                + ", numUsages=" + numUsages
                + ", searchHistory=" + searchHistory
                + ", searchCount=" + searchCount
                + '}';
    }
}