package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabFindingCustomRiskScoresSetInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFindingUuidIsNull() {
        final GitLabFindingCustomRiskScoresSetInputBuilder builder =
                GitLabFindingCustomRiskScoresSetInputBuilder.builder(
                                ModelCatalogFixtures.findingCustomRiskScoresSetInput())
                        .findingUuid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("findingUuid");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabFindingCustomRiskScoresSetInput input = GitLabFindingCustomRiskScoresSetInputBuilder.builder()
                .findingUuid("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("findingUuid", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabFindingCustomRiskScoresSetInput input = GitLabFindingCustomRiskScoresSetInputBuilder.builder()
                .findingUuid("x")
                .riskScore(OptionalNull.of(1.5))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("findingUuid", "x"), entry("riskScore", 1.5));
    }

    @Test
    void toVariable_shouldSendNull_whenRiskScoreIsExplicitlyNull() {
        final GitLabFindingCustomRiskScoresSetInput input = GitLabFindingCustomRiskScoresSetInputBuilder.builder()
                .findingUuid("x")
                .riskScore(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("riskScore", null);
    }
}
