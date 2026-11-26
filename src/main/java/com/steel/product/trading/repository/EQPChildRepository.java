package com.steel.product.trading.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.steel.product.trading.entity.EQPChildEntity;

@Repository
public interface EQPChildRepository extends JpaRepository<EQPChildEntity, Integer> {

	@Modifying
	@Transactional
	@Query("update EQPChildEntity inward set inward.isDeleted = true, inward.updatedBy=:userId, inward.updatedOn=CURRENT_TIMESTAMP where inward.enquiryChildId in :enquiryChildIds")
	void deleteData(@Param("enquiryChildIds") List<Integer> enquiryChildId, @Param("userId") Integer userId);

	@Modifying
	@Transactional
	@Query("update EQPChildEntity inward set inward.isDeleted = true, inward.updatedBy=:userId, inward.updatedOn=CURRENT_TIMESTAMP where inward.enquiryId.enquiryId in :enquiryIds and inward.status='ENQUIRY'")
	void deleteEnquiryChildData(@Param("enquiryIds") List<Integer> enquiryIds, @Param("userId") Integer userId);

	@Modifying
	@Transactional
	@Query("update EQPChildEntity inward set inward.quoteCreatedBy=null, inward.quoteUpdatedBy=null, inward.quoteCreatedOn=null, inward.quoteUpdatedOn=null, inward.status='ENQUIRY', inward.updatedBy=:userId, inward.updatedOn=CURRENT_TIMESTAMP where inward.enquiryId.enquiryId in :enquiryIds and inward.status='QUOTE'")
	void deleteQuoteChildData(@Param("enquiryIds") List<Integer> enquiryIds, @Param("userId") Integer userId);

	@Modifying
	@Transactional
	@Query("update EQPChildEntity inward set inward.proformaCreatedBy=null, inward.proformaUpdatedBy=null, inward.proformaCreatedOn=null, inward.proformaUpdatedOn=null, inward.status='QUOTE', inward.updatedBy=:userId, inward.updatedOn=CURRENT_TIMESTAMP where inward.enquiryId.enquiryId in :enquiryIds and inward.status='PROFORMA'")
	void deleteProformaChildData(@Param("enquiryIds") List<Integer> enquiryIds, @Param("userId") Integer userId);

	@Modifying
	@Transactional
	@Query(value = "update trading_eqp_items childinward set childinward.status='DO', childinward.updated_by=:userId, childinward.updated_on=CURRENT_TIMESTAMP where childinward.enquiryid = :enquiryIds and childinward.status='PROFORMA'", nativeQuery = true)
	void updateChildDOStatus(@Param("enquiryIds") Integer enquiryIds, @Param("userId") Integer userId);
	
	@Modifying
	@Transactional
	@Query(value = "update trading_eqp_items childinward set childinward.status='PROFORMA', childinward.updated_by=:userId, childinward.updated_on=CURRENT_TIMESTAMP where childinward.enquiryid in :enquiryIds and childinward.status='DO'", nativeQuery = true)
	void deleteDOChildData(@Param("enquiryIds") List<Integer> enquiryIds, @Param("userId") Integer userId);

	@Modifying
	@Transactional
	@Query(value = "update trading_eqp_items childinward set childinward.status='DC', childinward.updated_by=:userId, childinward.updated_on=CURRENT_TIMESTAMP where childinward.enquiryid = :enquiryIds and childinward.status='DO'", nativeQuery = true)
	void updateChildDCStatus(@Param("enquiryIds") Integer enquiryIds, @Param("userId") Integer userId);

	@Modifying
	@Transactional
	@Query(value = "update trading_eqp_items childinward set childinward.status='DO', childinward.dc_qty1=NULL, childinward.dc_qty2=NULL, childinward.updated_by=:userId, childinward.updated_on=CURRENT_TIMESTAMP where childinward.enquiryid in :enquiryIds and childinward.status='DC'", nativeQuery = true)
	void deleteDCChildData(@Param("enquiryIds") List<Integer> enquiryIds, @Param("userId") Integer userId);


	@Modifying
	@Transactional
	@Query(value = "update trading_eqp_items child set child.dc_qty1=:qty1, child.dc_qty2=:qty2, child.updated_by=:userId, child.updated_on=CURRENT_TIMESTAMP "
			+ "where child.enquiry_child_id = :childId and child.enquiryid = :enquiryId and child.is_deleted = 0", nativeQuery = true)
	int updateDcQuantity(@Param("enquiryId") Integer enquiryId, @Param("childId") Integer childId,
			@Param("qty1") java.math.BigDecimal qty1, @Param("qty2") java.math.BigDecimal qty2, @Param("userId") Integer userId);
}
