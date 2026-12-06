package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityAttributeProjectUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitLabSecurityAttributeProjectUpdateInputBuilder builder =
                GitLabSecurityAttributeProjectUpdateInputBuilder.builder(
                                ModelCatalogFixtures.securityAttributeProjectUpdateInput())
                        .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityAttributeProjectUpdateInput input =
                GitLabSecurityAttributeProjectUpdateInputBuilder.builder()
                        .projectId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityAttributeProjectUpdateInput input =
                GitLabSecurityAttributeProjectUpdateInputBuilder.builder()
                        .clientMutationId("x")
                        .projectId("x")
                        .addAttributeIds(List.of("x"))
                        .removeAttributeIds(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectId", "x"),
                        entry("addAttributeIds", List.of("x")),
                        entry("removeAttributeIds", List.of("x")));
    }
}
