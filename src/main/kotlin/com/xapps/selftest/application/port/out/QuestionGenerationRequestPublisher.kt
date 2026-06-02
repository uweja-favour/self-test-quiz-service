package com.xapps.selftest.application.port.out

import com.xapps.dto.CreateSelfTestQuizRequest
import com.xapps.question_generation.JobId

interface QuestionGenerationRequestPublisher {
    suspend fun requestQuestionGeneration(
        userId: String,
        quizId: String,
        jobId: JobId,
        setup: CreateSelfTestQuizRequest
    )
}

