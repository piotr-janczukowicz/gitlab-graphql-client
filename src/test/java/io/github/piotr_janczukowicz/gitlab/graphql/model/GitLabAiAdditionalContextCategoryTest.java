package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiAdditionalContextCategoryTest extends AbstractOpenStringEnumTest<GitLabAiAdditionalContextCategory> {

    GitLabAiAdditionalContextCategoryTest() {
        super(
                GitLabAiAdditionalContextCategory.class,
                GitLabAiAdditionalContextCategory::of,
                GitLabAiAdditionalContextCategory::value,
                "unknown-value",
                GitLabAiAdditionalContextCategory.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabAiAdditionalContextCategory.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
