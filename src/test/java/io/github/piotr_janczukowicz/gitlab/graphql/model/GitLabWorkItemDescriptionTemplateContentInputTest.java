package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemDescriptionTemplateContentInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabWorkItemDescriptionTemplateContentInputBuilder builder =
                GitLabWorkItemDescriptionTemplateContentInputBuilder.builder(
                                ModelCatalogFixtures.workItemDescriptionTemplateContentInput())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitLabWorkItemDescriptionTemplateContentInputBuilder builder =
                GitLabWorkItemDescriptionTemplateContentInputBuilder.builder(
                                ModelCatalogFixtures.workItemDescriptionTemplateContentInput())
                        .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemDescriptionTemplateContentInput input =
                GitLabWorkItemDescriptionTemplateContentInputBuilder.builder()
                        .name("x")
                        .projectId(BigInteger.ONE)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("projectId", "1"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemDescriptionTemplateContentInput input =
                GitLabWorkItemDescriptionTemplateContentInputBuilder.builder()
                        .fromNamespace("x")
                        .name("x")
                        .projectId(BigInteger.ONE)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("fromNamespace", "x"), entry("name", "x"), entry("projectId", "1"));
    }
}
