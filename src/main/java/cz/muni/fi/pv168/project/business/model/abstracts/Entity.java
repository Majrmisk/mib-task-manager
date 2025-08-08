package cz.muni.fi.pv168.project.business.model.abstracts;

/**
 * Abstract base class for all entities in the business model.
 * Provides a common identifier field.
 */
public abstract class Entity {

    protected Long id;

    protected Entity(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
