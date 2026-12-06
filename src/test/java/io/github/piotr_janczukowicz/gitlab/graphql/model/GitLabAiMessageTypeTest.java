package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAiMessageTypeTest extends AbstractOpenStringEnumTest<GitLabAiMessageType> {

    GitLabAiMessageTypeTest() {
        super(
                GitLabAiMessageType.class,
                GitLabAiMessageType::of,
                GitLabAiMessageType::value,
                "unknown-value",
                GitLabAiMessageType.UNRECOGNIZED);
    }
}
