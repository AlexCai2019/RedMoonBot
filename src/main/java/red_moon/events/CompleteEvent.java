package red_moon.events;

import net.dv8tion.jda.api.events.interaction.command.CommandAutoCompleteInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.AutoCompleteQuery;
import net.dv8tion.jda.api.interactions.commands.Command;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;
import red_moon.commands.BirthdayCommand;

import java.util.ArrayList;
import java.util.List;

public class CompleteEvent extends ListenerAdapter
{
	private final List<Command.Choice> thirtyOne = List.of(
		new Command.Choice("1", 1L), new Command.Choice("2", 2L), new Command.Choice("3", 3L), new Command.Choice("4", 4L),
		new Command.Choice("5", 5L), new Command.Choice("6", 6L), new Command.Choice("7", 7L), new Command.Choice("8", 8L),
		new Command.Choice("9", 9L), new Command.Choice("10", 10L), new Command.Choice("11", 11L), new Command.Choice("12", 12L),
		new Command.Choice("13", 13L), new Command.Choice("14", 14L), new Command.Choice("15", 15L), new Command.Choice("16", 16L),
		new Command.Choice("17", 17L), new Command.Choice("18", 18L), new Command.Choice("19", 19L), new Command.Choice("20", 20L),
		new Command.Choice("21", 21L), new Command.Choice("22", 22L), new Command.Choice("23", 23L), new Command.Choice("24", 24L),
		new Command.Choice("25", 25L), new Command.Choice("26", 26L), new Command.Choice("27", 27L), new Command.Choice("28", 28L),
		new Command.Choice("29", 29L), new Command.Choice("30", 30L), new Command.Choice("31", 31L));

	private final List<Command.Choice> twentyFive = thirtyOne.subList(0, OptionData.MAX_CHOICES); //不得超過25個

	@Override
	public void onCommandAutoCompleteInteraction(CommandAutoCompleteInteractionEvent event)
	{
		if (!BirthdayCommand.NAME_BIRTHDAY.equals(event.getName())) //birthday
			return;

		AutoCompleteQuery focusedOption = event.getFocusedOption();
		if (!BirthdayCommand.OPTION_DATE.equals(focusedOption.getName())) //必須要是birthday date
			return;
		String optionValue = focusedOption.getValue();
		if (optionValue.isBlank()) //代表沒有填值
		{
			event.replyChoices(twentyFive).queue(); //直接給出1 ~ 25
			return;
		}

		List<Command.Choice> choices = new ArrayList<>(); //要回傳的選項
		for (Command.Choice choice : thirtyOne)
		{
			if (choice.getName().contains(optionValue)) //如果日期字串內有包含
			{
				choices.add(choice);
				if (choices.size() == OptionData.MAX_CHOICES) //不得超過25個
					break;
			}
		}
		event.replyChoices(choices).queue();
	}
}