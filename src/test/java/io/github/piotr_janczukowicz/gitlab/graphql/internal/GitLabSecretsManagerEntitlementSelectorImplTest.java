package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerEntitlementBlockedReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerEntitlementState;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecretsManagerEntitlementSelectorImplTest {

    private static final String RESPONSE = "{" + "\"betaProgramEnded\":true" + "," + "\"betaWindowEligible\":true" + ","
            + "\"blockedReason\":\"TRIAL_EXPIRED\"" + "," + "\"creditsRemaining\":1.5" + "," + "\"creditsTotal\":1.5"
            + "," + "\"gracePeriodEndDate\":\"2024-05-01\"" + "," + "\"offlineFlexLicense\":true" + ","
            + "\"offlineLicense\":true" + "," + "\"onDemandEnabled\":true" + "," + "\"state\":\"TRIAL_ELIGIBLE\"" + ","
            + "\"trialExpiresAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"trialStartedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabSecretsManagerEntitlementSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.betaProgramEnded());
        values.add(selector.betaWindowEligible());
        values.add(selector.blockedReason());
        values.add(selector.creditsRemaining());
        values.add(selector.creditsTotal());
        values.add(selector.gracePeriodEndDate());
        values.add(selector.offlineFlexLicense());
        values.add(selector.offlineLicense());
        values.add(selector.onDemandEnabled());
        values.add(selector.state());
        values.add(selector.trialExpiresAt());
        values.add(selector.trialStartedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecretsManagerEntitlementSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecretsManagerEntitlementSelectorImpl::new,
                GitLabSecretsManagerEntitlementSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        true,
                        GitLabSecretsManagerEntitlementBlockedReason.TRIAL_EXPIRED,
                        1.5,
                        1.5,
                        LocalDate.of(2024, 5, 1),
                        true,
                        true,
                        true,
                        GitLabSecretsManagerEntitlementState.TRIAL_ELIGIBLE,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
