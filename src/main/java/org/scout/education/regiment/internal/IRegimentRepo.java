package org.scout.education.regiment.internal;

import org.scout.education.regiment.Regiment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRegimentRepo extends JpaRepository<Regiment, Long> {

}
