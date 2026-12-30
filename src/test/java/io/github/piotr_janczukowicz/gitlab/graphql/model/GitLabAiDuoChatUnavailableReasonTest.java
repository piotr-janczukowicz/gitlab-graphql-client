package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAiDuoChatUnavailableReasonTest extends AbstractOpenStringEnumTest<GitLabAiDuoChatUnavailableReason> {

    GitLabAiDuoChatUnavailableReasonTest() {
        super(
                GitLabAiDuoChatUnavailableReason.class,
                GitLabAiDuoChatUnavailableReason::of,
                GitLabAiDuoChatUnavailableReason::value,
                "unknown-value",
                GitLabAiDuoChatUnavailableReason.UNRECOGNIZED);
    }
}
