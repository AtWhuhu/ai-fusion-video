package com.stonewu.fusion.mapper.generation;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.stonewu.fusion.entity.generation.GenerationSubmissionEntity;
import com.stonewu.fusion.service.generation.job.AssetImageReferenceSnapshot;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;

@Mapper
public interface GenerationSubmissionMapper extends BaseMapper<GenerationSubmissionEntity> {
    String lock(@Param("id") String id);

    long countActiveJobs(@Param("kind") String kind, @Param("taskId") long taskId);

    long countActiveJobsForApiConfig(@Param("apiConfigId") long apiConfigId);

    LocalDateTime selectLastActivityAtForApiConfig(@Param("apiConfigId") long apiConfigId);

    GenerationSubmissionEntity selectAgentInvocation(@Param("scope") String scope,
                                                     @Param("agentRunId") String agentRunId,
                                                     @Param("toolCallId") String toolCallId);

    AssetImageReferenceSnapshot selectAssetImageReferenceSnapshot(@Param("scope") String scope,
                                                                  @Param("agentRunId") String agentRunId);

    int insertQueued(@Param("row") GenerationSubmissionEntity row);

    int aggregate(@Param("state") String state, @Param("id") String id);

    String endedNode(@Param("id") String id, @Param("nodeRunId") String nodeRunId);
}
