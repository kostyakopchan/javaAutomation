package com.kostyakopchan.qa.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * POJO class representing User entity for API requests and responses.
 *
 * <p>Used for serialization/deserialization of JSON data in user-related API operations.
 * Supports both request body (name, job) and response body (all fields).</p>
 *
 * @see com.fasterxml.jackson.annotation.JsonProperty
 * @since 1.0
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class User {

    /** User's name */
    private String name;

    /** User's job title */
    private String job;

    /** Unique user identifier (from response) */
    private String id;

    /** Timestamp when user was created (from response) */
    private String createdAt;

    /** Timestamp when user was updated (from response) */
    private String updatedAt;

    /** Some random info about portal support when user was created (from response) */
    private Support support;

    /**
     * Default constructor required for Jackson deserialization.
     */
    public User() {
    }

    /**
     * Constructor for creating user request body.
     *
     * @param name user's name
     * @param job user's job title
     */
    public User(String name, String job) {
        this.name = name;
        this.job = job;
    }

    /**
     * Getter for user's name.
     *
     *
     * @return user's name
     */
    public String getName() {
        return this.name;
    }

    /** Setter for user's name. */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter for user's job.
     *
     *
     * @return user's job
     */
    public String getJob() {
        return this.job;
    }

    /** Setter for user's job. */
    public void setJob(String job) {
        this.job = job;
    }

    /**
     * Getter for user's ID.
     *
     *
     * @return user's ID
     */
    public String getId() {
        return this.id;
    }

    /** Setter for user's ID. */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Getter for user's creation date and time.
     *
     *
     * @return user's creation date and time
     */
    public String getCreatedAt() {
        return this.createdAt;
    }

    /** Setter for user's creation date and time. */
    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    /**
     * Getter for user's update date and time.
     *
     *
     * @return user's update date and time
     */
    public String getUpdatedAt() {
        return this.updatedAt;
    }

    /** Setter for user's update date and time. */
    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    /**
     * Getter for support field in response body.
     *
     *
     * @return support info from response body
     */
    public Support getSupport() {
        return this.support;
    }

    /** Support field setter */
    public void setSupport(Support support) {
        this.support = support;
    }
}
