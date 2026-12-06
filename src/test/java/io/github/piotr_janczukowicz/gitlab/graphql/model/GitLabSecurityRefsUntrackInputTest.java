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
class GitLabSecurityRefsUntrackInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRefIdsIsNull() {
        final GitLabSecurityRefsUntrackInputBuilder builder = GitLabSecurityRefsUntrackInputBuilder.builder(
                        ModelCatalogFixtures.securityRefsUntrackInput())
                .refIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("refIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityRefsUntrackInput input = GitLabSecurityRefsUntrackInputBuilder.builder()
                .refIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("refIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityRefsUntrackInput input = GitLabSecurityRefsUntrackInputBuilder.builder()
                .clientMutationId("x")
                .refIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("refIds", List.of("x")));
    }
}
