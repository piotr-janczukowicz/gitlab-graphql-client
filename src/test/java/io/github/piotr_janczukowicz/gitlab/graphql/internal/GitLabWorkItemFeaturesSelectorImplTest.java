package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHealthStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueEscalationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetAgentPlanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetAiSessionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetAssigneesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetAwardEmojiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetColorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCrmContactsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCurrentUserTodosSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCustomFieldsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDecisionLogSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDescriptionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDesignsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDevelopmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetEmailParticipantsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetErrorTrackingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetEscalationPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetEscalationStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetHealthStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetHierarchySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetIterationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetLabelsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetLinkedItemsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetLinkedResourcesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetNotesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetNotificationsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetParticipantsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetProgressSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetRequesterSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetRequirementLegacySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetSeveritySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetStartAndDueDateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetTestReportsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetTimeTrackingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetVerificationStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetVulnerabilitiesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetWeightSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemFeaturesSelectorImplTest {

    private static final String RESPONSE = "{" + "\"agentPlan\":{\"aiPlanningEnabled\": true}" + ","
            + "\"aiSession\":{\"agentPresenceHumanStatus\": \"x\"}" + "," + "\"assignees\":{\"type\": \"AGENT_PLAN\"}"
            + "," + "\"awardEmoji\":{\"downvotes\": 1}" + "," + "\"color\":{\"color\": \"x\"}" + ","
            + "\"crmContacts\":{\"contactsAvailable\": true}" + "," + "\"currentUserTodos\":{\"type\": \"AGENT_PLAN\"}"
            + "," + "\"customFields\":{\"type\": \"AGENT_PLAN\"}" + "," + "\"decisionLog\":{\"type\": \"AGENT_PLAN\"}"
            + "," + "\"description\":{\"description\": \"x\"}" + "," + "\"designs\":{\"type\": \"AGENT_PLAN\"}" + ","
            + "\"development\":{\"closingMergeRequestsCount\": 1}" + ","
            + "\"emailParticipants\":{\"type\": \"AGENT_PLAN\"}" + "," + "\"errorTracking\":{\"identifier\": \"1\"}"
            + "," + "\"escalationPolicy\":{\"type\": \"AGENT_PLAN\"}" + ","
            + "\"escalationStatus\":{\"escalationStatus\": \"TRIGGERED\"}" + ","
            + "\"healthStatus\":{\"healthStatus\": \"onTrack\"}" + "," + "\"hierarchy\":{\"hasChildren\": true}" + ","
            + "\"iteration\":{\"type\": \"AGENT_PLAN\"}" + "," + "\"labels\":{\"type\": \"AGENT_PLAN\"}" + ","
            + "\"linkedItems\":{\"blocked\": true}" + "," + "\"linkedResources\":{\"type\": \"AGENT_PLAN\"}" + ","
            + "\"milestone\":{\"type\": \"AGENT_PLAN\"}" + "," + "\"notes\":{\"discussionLocked\": true}" + ","
            + "\"notifications\":{\"subscribed\": true}" + "," + "\"participants\":{\"type\": \"AGENT_PLAN\"}" + ","
            + "\"progress\":{\"currentValue\": 1}" + "," + "\"requester\":{\"email\": \"x\"}" + ","
            + "\"requirementLegacy\":{\"type\": \"AGENT_PLAN\"}" + "," + "\"severity\":{\"severity\": \"UNKNOWN\"}"
            + "," + "\"startAndDueDate\":{\"dueDate\": \"2024-05-01\"}" + "," + "\"status\":{\"type\": \"AGENT_PLAN\"}"
            + "," + "\"testReports\":{\"type\": \"AGENT_PLAN\"}" + "," + "\"timeTracking\":{\"timeEstimate\": 1}" + ","
            + "\"verificationStatus\":{\"type\": \"AGENT_PLAN\"}" + ","
            + "\"vulnerabilities\":{\"type\": \"AGENT_PLAN\"}" + "," + "\"weight\":{\"rolledUpCompletedWeight\": 1}"
            + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemFeaturesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agentPlan(GitLabWorkItemWidgetAgentPlanSelector::aiPlanningEnabled));
        values.add(selector.aiSession(GitLabWorkItemWidgetAiSessionSelector::agentPresenceHumanStatus));
        values.add(selector.assignees(GitLabWorkItemWidgetAssigneesSelector::type));
        values.add(selector.awardEmoji(GitLabWorkItemWidgetAwardEmojiSelector::downvotes));
        values.add(selector.color(GitLabWorkItemWidgetColorSelector::color));
        values.add(selector.crmContacts(GitLabWorkItemWidgetCrmContactsSelector::contactsAvailable));
        values.add(selector.currentUserTodos(GitLabWorkItemWidgetCurrentUserTodosSelector::type));
        values.add(selector.customFields(GitLabWorkItemWidgetCustomFieldsSelector::type));
        values.add(selector.decisionLog(GitLabWorkItemWidgetDecisionLogSelector::type));
        values.add(selector.description(GitLabWorkItemWidgetDescriptionSelector::description));
        values.add(selector.designs(GitLabWorkItemWidgetDesignsSelector::type));
        values.add(selector.development(GitLabWorkItemWidgetDevelopmentSelector::closingMergeRequestsCount));
        values.add(selector.emailParticipants(GitLabWorkItemWidgetEmailParticipantsSelector::type));
        values.add(selector.errorTracking(GitLabWorkItemWidgetErrorTrackingSelector::identifier));
        values.add(selector.escalationPolicy(GitLabWorkItemWidgetEscalationPolicySelector::type));
        values.add(selector.escalationStatus(GitLabWorkItemWidgetEscalationStatusSelector::escalationStatus));
        values.add(selector.healthStatus(GitLabWorkItemWidgetHealthStatusSelector::healthStatus));
        values.add(selector.hierarchy(GitLabWorkItemWidgetHierarchySelector::hasChildren));
        values.add(selector.iteration(GitLabWorkItemWidgetIterationSelector::type));
        values.add(selector.labels(GitLabWorkItemWidgetLabelsSelector::type));
        values.add(selector.linkedItems(GitLabWorkItemWidgetLinkedItemsSelector::blocked));
        values.add(selector.linkedResources(GitLabWorkItemWidgetLinkedResourcesSelector::type));
        values.add(selector.milestone(GitLabWorkItemWidgetMilestoneSelector::type));
        values.add(selector.notes(GitLabWorkItemWidgetNotesSelector::discussionLocked));
        values.add(selector.notifications(GitLabWorkItemWidgetNotificationsSelector::subscribed));
        values.add(selector.participants(GitLabWorkItemWidgetParticipantsSelector::type));
        values.add(selector.progress(GitLabWorkItemWidgetProgressSelector::currentValue));
        values.add(selector.requester(GitLabWorkItemWidgetRequesterSelector::email));
        values.add(selector.requirementLegacy(GitLabWorkItemWidgetRequirementLegacySelector::type));
        values.add(selector.severity(GitLabWorkItemWidgetSeveritySelector::severity));
        values.add(selector.startAndDueDate(GitLabWorkItemWidgetStartAndDueDateSelector::dueDate));
        values.add(selector.status(GitLabWorkItemWidgetStatusSelector::type));
        values.add(selector.testReports(GitLabWorkItemWidgetTestReportsSelector::type));
        values.add(selector.timeTracking(GitLabWorkItemWidgetTimeTrackingSelector::timeEstimate));
        values.add(selector.verificationStatus(GitLabWorkItemWidgetVerificationStatusSelector::type));
        values.add(selector.vulnerabilities(GitLabWorkItemWidgetVulnerabilitiesSelector::type));
        values.add(selector.weight(GitLabWorkItemWidgetWeightSelector::rolledUpCompletedWeight));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemFeaturesSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemFeaturesSelectorImpl::new,
                GitLabWorkItemFeaturesSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        "x",
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        1,
                        "x",
                        true,
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        "x",
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        1,
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        BigInteger.ONE,
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        GitLabIssueEscalationStatus.TRIGGERED,
                        GitLabHealthStatus.ON_TRACK,
                        true,
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        true,
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        true,
                        true,
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        1,
                        "x",
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        GitLabIssuableSeverity.UNKNOWN,
                        LocalDate.of(2024, 5, 1),
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        1,
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        1);
    }
}
