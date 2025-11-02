package org.example.service;

import java.util.List;
import java.util.Optional;

public interface ComponentService<D, E, ID> {

	D save(D entityDto);

	E findById(ID entityId);

	List<D> findAll();

	Optional<D> update(D entityDto);

	void delete(D entityDto);
}
