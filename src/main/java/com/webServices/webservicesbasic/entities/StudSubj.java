package com.webServices.webservicesbasic.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import javax.persistence.*;

/**
 *
 * @author User
 */


@Entity
@Table(name = "STUD_SUBJ")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StudSubj implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "STUD_SUBJ")
    private Long studSubj;
    @JsonIgnore
    @JoinColumn(name = "STUDENT_ID", referencedColumnName = "STUDENT_ID")
    @ManyToOne
    private Student studentId;
    @JoinColumn(name = "SUBJECT_ID", referencedColumnName = "SUBJECT_ID")
    @ManyToOne
    private Subject subjectId;



    @Override
    public int hashCode() {
        int hash = 0;
        hash += (studSubj != null ? studSubj.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof StudSubj)) {
            return false;
        }
        StudSubj other = (StudSubj) object;
        if ((this.studSubj == null && other.studSubj != null) || (this.studSubj != null && !this.studSubj.equals(other.studSubj))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.StudSubj[ studSubj=" + studSubj + " ]";
    }
    
}
