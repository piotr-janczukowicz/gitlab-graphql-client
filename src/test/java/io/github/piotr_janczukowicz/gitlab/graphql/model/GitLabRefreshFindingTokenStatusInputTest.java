package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRefreshFindingTokenStatusInputTest {

    @Test
    void constructor_shouldRefuseNull_whenVulnerabilityIdIsNull() {
        final GitLabRefreshFindingTokenStatusInputBuilder builder = GitLabRefreshFindingTokenStatusInputBuilder.builder(
                        ModelCatalogFixtures.refreshFindingTokenStatusInput())
                .vulnerabilityId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("vulnerabilityId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabRefreshFindingTokenStatusInput input = GitLabRefreshFindingTokenStatusInputBuilder.builder()
                .vulnerabilityId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("vulnerabilityId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabRefreshFindingTokenStatusInput input = GitLabRefreshFindingTokenStatusInputBuilder.builder()
                .clientMutationId("x")
                .vulnerabilityId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("vulnerabilityId", "x"));
    }
}
