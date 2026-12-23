package com.sunbeam.Dao;

import java.util.List;

import com.sunbeam.pojos.Candidate;

public interface CandidateDao extends AutoCloseable {
	List<Candidate> findAllCandidates() throws Exception;

	Candidate findCandidateById(int id) throws Exception;

	int saveCandidate(Candidate c) throws Exception;

	int updateCandidate(Candidate c) throws Exception;

	int deleteCandidateById(int id) throws Exception;

	int incrementVote(int C_Id) throws Exception;

}
